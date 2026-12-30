package com.example.catalogo.media;

import com.example.catalogo.media.item.MediaItem;
import com.example.catalogo.media.item.MediaType;
import com.example.catalogo.media.movie.Movie;
import com.example.catalogo.media.movie.MovieService;
import com.example.catalogo.media.series.Episode;
import com.example.catalogo.media.series.Series;
import com.example.catalogo.media.series.SeriesService;
import com.example.catalogo.media.seed.TmdbSeedScheduler;
import com.example.catalogo.shared.tmdb.TmdbClient;
import com.example.catalogo.storage.media.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import uk.co.conoregan.themoviedbapi.model.core.Genre;
import uk.co.conoregan.themoviedbapi.model.core.ProductionCountry;
import uk.co.conoregan.themoviedbapi.model.core.TvSeries;
import uk.co.conoregan.themoviedbapi.model.movies.MovieDb;
import uk.co.conoregan.themoviedbapi.model.tv.core.TvSeason;
import uk.co.conoregan.themoviedbapi.model.tv.season.TvSeasonDb;
import uk.co.conoregan.themoviedbapi.model.tv.season.TvSeasonEpisode;
import uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;

@SpringBootTest
@ActiveProfiles("test")
class TmdbSeedIntegrationTests {

    @MockitoBean
    private TmdbClient tmdbClient;

    @Autowired
    private MovieService movieService;

    @Autowired
    private SeriesService seriesService;

    @Autowired
    private MediaItemRepository mediaItemRepository;

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private SeriesRepository seriesRepository;

    @Autowired
    private EpisodeRepository episodeRepository;

    @Autowired
    private GenreRepository genreRepository;

    @Autowired
    private MediaGenreRepository mediaGenreRepository;

    @Autowired
    private MediaPersonRepository mediaPersonRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private PersonRepository personRepository;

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
    @DisplayName("Should seed popular movies from TMDB idempotently without duplicating records")
    void shouldSeedPopularMoviesIdempotently() throws Exception {
        uk.co.conoregan.themoviedbapi.model.core.Movie summary = new uk.co.conoregan.themoviedbapi.model.core.Movie();
        summary.setId(27205);
        summary.setTitle("Inception");

        MovieDb details = new MovieDb();
        details.setId(27205);
        details.setTitle("Inception");
        details.setOverview("A thief who steals corporate secrets through dream-sharing technology.");
        details.setReleaseDate("2010-07-16");
        details.setRuntime(148);
        details.setPosterPath("/poster-inception.jpg");
        details.setOriginCountry(List.of("US"));

        ProductionCountry usa = new ProductionCountry();
        usa.setIsoCode("US");
        usa.setName("United States of America");
        details.setProductionCountries(List.of(usa));

        Genre sciFi = new Genre();
        sciFi.setId(878);
        sciFi.setName("Sci-Fi");
        details.setGenres(List.of(sciFi));

        when(tmdbClient.isConfigured()).thenReturn(true);
        when(tmdbClient.getPopularMovies(anyString(), eq(1), anyString())).thenReturn(List.of(summary));
        when(tmdbClient.getMovieDetails(eq(27205), anyString())).thenReturn(details);

        int firstRun = movieService.seedPopularMovies(1);
        int secondRun = movieService.seedPopularMovies(1);

        assertThat(firstRun).isEqualTo(1);
        assertThat(secondRun).isEqualTo(1);
        assertThat(mediaItemRepository.findByMediaType(MediaType.MOVIE)).hasSize(1);
        assertThat(movieRepository.findAll()).hasSize(1);
        assertThat(genreRepository.findByNameIgnoreCase("Sci-Fi")).isPresent();

        MediaItem item = mediaItemRepository.findByMediaType(MediaType.MOVIE).getFirst();
        Movie movie = movieRepository.findById(item.getId()).orElseThrow();

        assertThat(item.getTitle()).isEqualTo("Inception");
        assertThat(item.getReleaseYear()).isEqualTo(2010);
        assertThat(item.getNationality()).isEqualTo("United States of America");
        assertThat(item.getCoverImageKey()).isEqualTo("https://image.tmdb.org/t/p/w500/poster-inception.jpg");
        assertThat(movie.getDurationMinutes()).isEqualTo(148);
        assertThat(mediaGenreRepository.findByIdMediaItemId(item.getId())).hasSize(1);
    }

    @Test
    @DisplayName("Should seed popular series and episodes from TMDB while skipping season 0 specials")
    void shouldSeedPopularSeriesAndEpisodesIdempotently() throws Exception {
        TvSeries summary = new TvSeries();
        summary.setId(70523);
        summary.setName("Dark");

        TvSeriesDb details = new TvSeriesDb();
        details.setId(70523);
        details.setName("Dark");
        details.setOverview("A missing child sets four families on a frantic hunt for answers.");
        details.setFirstAirDate("2017-12-01");
        details.setNumberOfSeasons(3);
        details.setNumberOfEpisodes(26);
        details.setOriginCountry(List.of("DE"));
        details.setPosterPath("/poster-dark.jpg");

        Genre mystery = new Genre();
        mystery.setId(9648);
        mystery.setName("Mystery");
        details.setGenres(List.of(mystery));

        TvSeason specials = new TvSeason();
        specials.setSeasonNumber(0);
        TvSeason season1 = new TvSeason();
        season1.setSeasonNumber(1);
        details.setSeasons(List.of(specials, season1));

        TvSeasonEpisode ep1 = new TvSeasonEpisode();
        ep1.setSeasonNumber(1);
        ep1.setEpisodeNumber(1);
        ep1.setName("Secrets");
        ep1.setOverview("In 2019, a local boy's disappearance stokes fear.");
        ep1.setAirDate("2017-12-01");
        ep1.setRuntime(51);

        TvSeasonDb season1Db = new TvSeasonDb();
        season1Db.setSeasonNumber(1);
        season1Db.setEpisodes(List.of(ep1));

        when(tmdbClient.isConfigured()).thenReturn(true);
        when(tmdbClient.getPopularSeries(anyString(), eq(1))).thenReturn(List.of(summary));
        when(tmdbClient.getSeriesDetails(eq(70523), anyString())).thenReturn(details);
        when(tmdbClient.getSeasonDetails(eq(70523), eq(1), anyString())).thenReturn(season1Db);

        int firstRun = seriesService.seedPopularSeries(1);
        int secondRun = seriesService.seedPopularSeries(1);

        assertThat(firstRun).isEqualTo(1);
        assertThat(secondRun).isEqualTo(1);
        assertThat(mediaItemRepository.findByMediaType(MediaType.SERIES)).hasSize(1);
        assertThat(seriesRepository.findAll()).hasSize(1);

        MediaItem item = mediaItemRepository.findByMediaType(MediaType.SERIES).getFirst();
        Series series = seriesRepository.findById(item.getId()).orElseThrow();
        List<Episode> episodes = episodeRepository
                .findBySeriesMediaItemIdOrderBySeasonNumberAscEpisodeNumberAsc(series.getMediaItemId());

        assertThat(item.getTitle()).isEqualTo("Dark");
        assertThat(item.getReleaseYear()).isEqualTo(2017);
        assertThat(item.getNationality()).isEqualTo("DE");
        assertThat(series.getTotalSeasons()).isEqualTo(3);
        assertThat(series.getTotalEpisodes()).isEqualTo(26);
        assertThat(episodes).hasSize(1);
        assertThat(episodes.getFirst().getTitle()).isEqualTo("Secrets");
        assertThat(episodes.getFirst().getReleaseDate()).isEqualTo(LocalDate.of(2017, 12, 1));
        assertThat(episodes.getFirst().getDurationMinutes()).isEqualTo(51);
    }

    @Test
    @DisplayName("Should skip scheduler execution gracefully when TMDB API key is not configured")
    void shouldSkipSchedulerWhenNotConfigured() {
        when(tmdbClient.isConfigured()).thenReturn(false);

        TmdbSeedScheduler scheduler = new TmdbSeedScheduler(movieService, seriesService, tmdbClient);
        scheduler.seedMoviesAndSeries();

        assertThat(mediaItemRepository.findAll()).isEmpty();
    }
}
