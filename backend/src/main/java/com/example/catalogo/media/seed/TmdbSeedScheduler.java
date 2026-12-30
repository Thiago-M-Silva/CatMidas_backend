package com.example.catalogo.media.seed;

import com.example.catalogo.media.movie.MovieService;
import com.example.catalogo.media.series.SeriesService;
import com.example.catalogo.shared.tmdb.TmdbClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(prefix = "catmidas.tmdb.seed", name = "enabled", havingValue = "true", matchIfMissing = true)
public class TmdbSeedScheduler {

    private static final Logger log = LoggerFactory.getLogger(TmdbSeedScheduler.class);

    private final MovieService movieService;
    private final SeriesService seriesService;
    private final TmdbClient tmdbClient;

    public TmdbSeedScheduler(MovieService movieService, SeriesService seriesService, TmdbClient tmdbClient) {
        this.movieService = movieService;
        this.seriesService = seriesService;
        this.tmdbClient = tmdbClient;
    }

    @Scheduled(
            cron = "${catmidas.tmdb.seed.cron:0 0 3 * * *}",
            zone = "${catmidas.tmdb.seed.zone:America/Sao_Paulo}"
    )
    public void seedMoviesAndSeries() {
        if (!tmdbClient.isConfigured()) {
            log.warn("Scheduled TMDB seed skipped because TMDB_API_KEY is not configured.");
            return;
        }

        log.info("Starting scheduled TMDB seed for movies and series...");
        int moviesSynced = movieService.seedPopularMovies();
        int seriesSynced = seriesService.seedPopularSeries();
        log.info("Scheduled TMDB seed completed: {} movies and {} series synced.", moviesSynced, seriesSynced);
    }
}
