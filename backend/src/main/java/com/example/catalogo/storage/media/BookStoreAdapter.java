package com.example.catalogo.storage.media;

import com.example.catalogo.media.book.Book;
import com.example.catalogo.media.book.BookStore;
import com.example.catalogo.media.genre.Genre;
import com.example.catalogo.media.genre.MediaGenre;
import com.example.catalogo.media.genre.MediaGenreId;
import com.example.catalogo.media.item.MediaItem;
import com.example.catalogo.media.item.MediaType;
import com.example.catalogo.media.person.MediaPerson;
import com.example.catalogo.media.person.MediaPersonId;
import com.example.catalogo.media.person.Person;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Component
class BookStoreAdapter implements BookStore {

    private static final String AUTHOR_ROLE = "AUTHOR";

    private final MediaItemRepository mediaItemRepository;
    private final BookRepository bookRepository;
    private final GenreRepository genreRepository;
    private final MediaGenreRepository mediaGenreRepository;
    private final PersonRepository personRepository;
    private final MediaPersonRepository mediaPersonRepository;

    BookStoreAdapter(
            MediaItemRepository mediaItemRepository,
            BookRepository bookRepository,
            GenreRepository genreRepository,
            MediaGenreRepository mediaGenreRepository,
            PersonRepository personRepository,
            MediaPersonRepository mediaPersonRepository
    ) {
        this.mediaItemRepository = mediaItemRepository;
        this.bookRepository = bookRepository;
        this.genreRepository = genreRepository;
        this.mediaGenreRepository = mediaGenreRepository;
        this.personRepository = personRepository;
        this.mediaPersonRepository = mediaPersonRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MediaItem> findMediaItemByIsbn(String isbn) {
        if (isbn == null || isbn.isBlank()) {
            return Optional.empty();
        }
        return bookRepository.findByIsbn(isbn)
                .flatMap(book -> mediaItemRepository.findById(book.getMediaItemId()));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MediaItem> findMediaItem(String title, Integer releaseYear) {
        if (releaseYear != null) {
            return mediaItemRepository.findFirstByTitleIgnoreCaseAndMediaTypeAndReleaseYear(
                    title, MediaType.BOOK, releaseYear
            );
        }
        return mediaItemRepository.findFirstByTitleIgnoreCaseAndMediaType(title, MediaType.BOOK);
    }

    @Override
    @Transactional
    public Book saveOrUpdateBook(
            MediaItem mediaItem,
            Integer pageCount,
            String isbn,
            List<String> genreNames,
            List<String> authorNames
    ) {
        MediaItem savedItem = mediaItemRepository.save(mediaItem);

        Book book = bookRepository.findById(savedItem.getId()).orElseGet(() -> {
            Book created = new Book();
            created.setMediaItem(savedItem);
            return created;
        });
        book.setPageCount(pageCount);
        if (isbn != null && !isbn.isBlank()) {
            Optional<Book> existingWithIsbn = bookRepository.findByIsbn(isbn);
            if (existingWithIsbn.isEmpty() || existingWithIsbn.get().getMediaItemId().equals(savedItem.getId())) {
                book.setIsbn(isbn);
            }
        }
        Book savedBook = bookRepository.save(book);

        linkGenres(savedItem, genreNames);
        linkAuthors(savedItem, authorNames);
        return savedBook;
    }

    private void linkGenres(MediaItem mediaItem, List<String> genreNames) {
        if (genreNames == null || genreNames.isEmpty()) {
            return;
        }
        for (String rawName : genreNames) {
            if (rawName == null || rawName.isBlank()) {
                continue;
            }
            String normalized = rawName.trim();
            if (normalized.length() > 100) {
                normalized = normalized.substring(0, 100);
            }
            final String genreName = normalized;
            Genre genre = genreRepository.findByNameIgnoreCase(genreName)
                    .orElseGet(() -> genreRepository.save(new Genre(genreName)));

            MediaGenreId linkId = new MediaGenreId(mediaItem.getId(), genre.getId());
            if (!mediaGenreRepository.existsById(linkId)) {
                mediaGenreRepository.save(new MediaGenre(mediaItem, genre));
            }
        }
    }

    private void linkAuthors(MediaItem mediaItem, List<String> authorNames) {
        if (authorNames == null || authorNames.isEmpty()) {
            return;
        }
        for (String rawAuthor : authorNames) {
            if (rawAuthor == null || rawAuthor.isBlank()) {
                continue;
            }
            String normalized = rawAuthor.trim();
            if (normalized.length() > 255) {
                normalized = normalized.substring(0, 255);
            }
            final String authorName = normalized;
            Person person = personRepository.findFirstByNameIgnoreCase(authorName)
                    .orElseGet(() -> {
                        Person created = new Person();
                        created.setName(authorName);
                        return personRepository.save(created);
                    });

            MediaPersonId linkId = new MediaPersonId(mediaItem.getId(), person.getId(), AUTHOR_ROLE);
            if (!mediaPersonRepository.existsById(linkId)) {
                mediaPersonRepository.save(new MediaPerson(mediaItem, person, AUTHOR_ROLE));
            }
        }
    }
}
