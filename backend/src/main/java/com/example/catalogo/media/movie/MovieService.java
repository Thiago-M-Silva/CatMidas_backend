package com.example.catalogo.media.movie;

import com.example.catalogo.media.item.MediaItem;
import com.example.catalogo.media.item.MediaType;
import com.example.catalogo.shared.tmdb.TmdbClient;
import com.example.catalogo.shared.tmdb.TmdbMappingSupport;
import com.example.catalogo.shared.tmdb.TmdbProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import uk.co.conoregan.themoviedbapi.model.movies.MovieDb;
import uk.co.conoregan.themoviedbapi.tools.TmdbException;

import java.util.List;

@Service
public class MovieService {

    private static final Logger log = LoggerFactory.getLogger(MovieService.class);

    private final TmdbClient tmdbClient;
    private final TmdbProperties tmdbProperties;
    private final MovieStore movieStore;

    public MovieService(TmdbClient tmdbClient, TmdbProperties tmdbProperties, MovieStore movieStore) {
        this.tmdbClient = tmdbClient;
        this.tmdbProperties = tmdbProperties;
        this.movieStore = movieStore;
    }

    public int seedPopularMovies() {
        return seedPopularMovies(tmdbProperties.getSeed().getMoviesPages());
    }

    public int seedPopularMovies(int pages) {
        if (!tmdbClient.isConfigured()) {
            log.warn("Skipping TMDB movie seed: catmidas.tmdb.api-key (TMDB_API_KEY) is not configured.");
            return 0;
        }

        int safePages = Math.max(1, pages);
        int processedCount = 0;

        for (int page = 1; page <= safePages; page++) {
            List<uk.co.conoregan.themoviedbapi.model.core.Movie> popularMovies;
            try {
                popularMovies = tmdbClient.getPopularMovies(
                        tmdbProperties.getLanguage(),
                        page,
                        tmdbProperties.getRegion()
                );
            } catch (TmdbException ex) {
                log.error("Failed to fetch popular movies page {} from TMDB: {}", page, ex.getMessage(), ex);
                break;
            }

            for (uk.co.conoregan.themoviedbapi.model.core.Movie summary : popularMovies) {
                if (summary == null || summary.getId() <= 0) {
                    continue;
                }
                try {
                    MovieDb details = tmdbClient.getMovieDetails(summary.getId(), tmdbProperties.getLanguage());
                    if (details != null && upsertMovie(details)) {
                        processedCount++;
                    }
                } catch (TmdbException ex) {
                    log.warn("Failed to fetch TMDB movie details for id={}: {}", summary.getId(), ex.getMessage());
                }
            }
        }

        log.info("TMDB movie seed finished: {} movies synced across {} page(s).", processedCount, safePages);
        return processedCount;
    }

    private boolean upsertMovie(MovieDb details) {
        String title = TmdbMappingSupport.truncate(details.getTitle(), 255);
        if (title == null) {
            return false;
        }

        Integer releaseYear = TmdbMappingSupport.parseReleaseYear(details.getReleaseDate());
        MediaItem mediaItem = movieStore.findMediaItem(title, releaseYear).orElseGet(MediaItem::new);

        mediaItem.setTitle(title);
        mediaItem.setMediaType(MediaType.MOVIE);
        mediaItem.setReleaseYear(releaseYear);
        mediaItem.setDescription(details.getOverview());
        mediaItem.setNationality(
                TmdbMappingSupport.resolveNationality(details.getProductionCountries(), details.getOriginCountry())
        );
        mediaItem.setCoverImageKey(
                TmdbMappingSupport.buildCoverImageUrl(tmdbProperties.getImageBaseUrl(), details.getPosterPath())
        );

        Integer durationMinutes = details.getRuntime() != null && details.getRuntime() >= 0
                ? details.getRuntime()
                : 0;
        List<String> genreNames = TmdbMappingSupport.extractGenreNames(details.getGenres());

        movieStore.saveOrUpdateMovie(mediaItem, durationMinutes, genreNames);
        return true;
    }
}
