package com.example.catalogo.media;

import com.example.catalogo.media.book.Book;
import com.example.catalogo.media.book.BookService;
import com.example.catalogo.media.item.MediaItem;
import com.example.catalogo.media.item.MediaType;
import com.example.catalogo.media.seed.GoogleBooksSeedScheduler;
import com.example.catalogo.shared.googlebooks.GoogleBooksClient;
import com.example.catalogo.shared.googlebooks.GoogleBooksVolume;
import com.example.catalogo.storage.media.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;

@SpringBootTest
@ActiveProfiles("test")
class GoogleBooksSeedIntegrationTests {

    @MockitoBean
    private GoogleBooksClient googleBooksClient;

    @Autowired
    private BookService bookService;

    @Autowired
    private MediaItemRepository mediaItemRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private GenreRepository genreRepository;

    @Autowired
    private MediaGenreRepository mediaGenreRepository;

    @Autowired
    private PersonRepository personRepository;

    @Autowired
    private MediaPersonRepository mediaPersonRepository;

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private SeriesRepository seriesRepository;

    @Autowired
    private EpisodeRepository episodeRepository;

    @BeforeEach
    void setUp() {
        mediaGenreRepository.deleteAll();
        mediaPersonRepository.deleteAll();
        episodeRepository.deleteAll();
        movieRepository.deleteAll();
        seriesRepository.deleteAll();
        bookRepository.deleteAll();
        mediaItemRepository.deleteAll();
        genreRepository.deleteAll();
        personRepository.deleteAll();
    }

    @Test
    @DisplayName("Should seed books from Google Books API idempotently with ISBN, genres, and authors")
    void shouldSeedBooksIdempotently() {
        GoogleBooksVolume duneVolume = new GoogleBooksVolume(
                "vol-dune-1",
                new GoogleBooksVolume.VolumeInfo(
                        "Dune",
                        null,
                        List.of("Frank Herbert"),
                        "Ace",
                        "1965-08-01",
                        "Set on the desert planet Arrakis, Dune tells the story of Paul Atreides.",
                        List.of(
                                new GoogleBooksVolume.IndustryIdentifier("ISBN_10", "0441172717"),
                                new GoogleBooksVolume.IndustryIdentifier("ISBN_13", "9780441172719")
                        ),
                        412,
                        List.of("Fiction / Science Fiction"),
                        new GoogleBooksVolume.ImageLinks(
                                "http://books.google.com/small-dune.jpg",
                                "http://books.google.com/thumb-dune.jpg"
                        ),
                        "en"
                )
        );

        when(googleBooksClient.isConfigured()).thenReturn(true);
        when(googleBooksClient.searchVolumes(eq("subject:science fiction"), anyString(), eq(0), anyInt(), anyString()))
                .thenReturn(List.of(duneVolume));

        int firstRun = bookService.seedBooks(List.of("subject:science fiction"), 1);
        int secondRun = bookService.seedBooks(List.of("subject:science fiction"), 1);

        assertThat(firstRun).isEqualTo(1);
        assertThat(secondRun).isEqualTo(1);
        assertThat(mediaItemRepository.findByMediaType(MediaType.BOOK)).hasSize(1);
        assertThat(bookRepository.findAll()).hasSize(1);

        MediaItem item = mediaItemRepository.findByMediaType(MediaType.BOOK).getFirst();
        Book book = bookRepository.findByIsbn("9780441172719").orElseThrow();

        assertThat(item.getTitle()).isEqualTo("Dune");
        assertThat(item.getReleaseYear()).isEqualTo(1965);
        assertThat(item.getCoverImageKey()).isEqualTo("https://books.google.com/thumb-dune.jpg");
        assertThat(book.getPageCount()).isEqualTo(412);
        assertThat(book.getMediaItemId()).isEqualTo(item.getId());

        assertThat(genreRepository.findByNameIgnoreCase("Fiction")).isPresent();
        assertThat(genreRepository.findByNameIgnoreCase("Science Fiction")).isPresent();
        assertThat(mediaGenreRepository.findByIdMediaItemId(item.getId())).hasSize(2);

        assertThat(personRepository.findFirstByNameIgnoreCase("Frank Herbert")).isPresent();
        assertThat(mediaPersonRepository.findByIdMediaItemId(item.getId())).hasSize(1);
        assertThat(mediaPersonRepository.findByIdMediaItemId(item.getId()).getFirst().getId().getRole())
                .isEqualTo("AUTHOR");
    }

    @Test
    @DisplayName("Should deduplicate book updates by ISBN even when title wording changes")
    void shouldUpdateExistingBookByIsbn() {
        GoogleBooksVolume initial = new GoogleBooksVolume(
                "vol-1",
                new GoogleBooksVolume.VolumeInfo(
                        "Duna",
                        null,
                        List.of("Frank Herbert"),
                        "Aleph",
                        "1965",
                        "Edicao 1",
                        List.of(new GoogleBooksVolume.IndustryIdentifier("ISBN_13", "9788576573135")),
                        680,
                        List.of("Fiction"),
                        null,
                        "pt"
                )
        );
        GoogleBooksVolume updated = new GoogleBooksVolume(
                "vol-1",
                new GoogleBooksVolume.VolumeInfo(
                        "Duna - Edicao Especial",
                        null,
                        List.of("Frank Herbert"),
                        "Aleph",
                        "1965",
                        "Edicao atualizada",
                        List.of(new GoogleBooksVolume.IndustryIdentifier("ISBN_13", "9788576573135")),
                        688,
                        List.of("Fiction"),
                        null,
                        "pt"
                )
        );

        when(googleBooksClient.isConfigured()).thenReturn(true);
        when(googleBooksClient.searchVolumes(eq("dune"), anyString(), eq(0), anyInt(), anyString()))
                .thenReturn(List.of(initial))
                .thenReturn(List.of(updated));

        bookService.seedBooks(List.of("dune"), 1);
        bookService.seedBooks(List.of("dune"), 1);

        assertThat(bookRepository.findAll()).hasSize(1);
        Book book = bookRepository.findByIsbn("9788576573135").orElseThrow();
        MediaItem item = mediaItemRepository.findById(book.getMediaItemId()).orElseThrow();
        assertThat(item.getTitle()).isEqualTo("Duna - Edicao Especial");
        assertThat(book.getPageCount()).isEqualTo(688);
    }

    @Test
    @DisplayName("Should skip Google Books scheduler gracefully when API key is not configured")
    void shouldSkipSchedulerWhenNotConfigured() {
        when(googleBooksClient.isConfigured()).thenReturn(false);

        GoogleBooksSeedScheduler scheduler = new GoogleBooksSeedScheduler(bookService, googleBooksClient);
        scheduler.seedBooks();

        assertThat(mediaItemRepository.findAll()).isEmpty();
    }
}
