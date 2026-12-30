package com.example.catalogo.media.series;

import com.example.catalogo.media.item.MediaItem;
import com.example.catalogo.media.item.MediaType;
import com.example.catalogo.shared.tmdb.TmdbClient;
import com.example.catalogo.shared.tmdb.TmdbMappingSupport;
import com.example.catalogo.shared.tmdb.TmdbProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import uk.co.conoregan.themoviedbapi.model.core.TvSeries;
import uk.co.conoregan.themoviedbapi.model.tv.core.TvSeason;
import uk.co.conoregan.themoviedbapi.model.tv.season.TvSeasonDb;
import uk.co.conoregan.themoviedbapi.model.tv.season.TvSeasonEpisode;
import uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb;
import uk.co.conoregan.themoviedbapi.tools.TmdbException;

import java.time.LocalDate;
import java.util.List;

@Service
public class SeriesService {

    private static final Logger log = LoggerFactory.getLogger(SeriesService.class);

    private final TmdbClient tmdbClient;
    private final TmdbProperties tmdbProperties;
    private final SeriesStore seriesStore;

    public SeriesService(TmdbClient tmdbClient, TmdbProperties tmdbProperties, SeriesStore seriesStore) {
        this.tmdbClient = tmdbClient;
        this.tmdbProperties = tmdbProperties;
        this.seriesStore = seriesStore;
    }

    public int seedPopularSeries() {
        return seedPopularSeries(tmdbProperties.getSeed().getSeriesPages());
    }

    public int seedPopularSeries(int pages) {
        if (!tmdbClient.isConfigured()) {
            log.warn("Skipping TMDB series seed: catmidas.tmdb.api-key (TMDB_API_KEY) is not configured.");
            return 0;
        }

        int safePages = Math.max(1, pages);
        int processedCount = 0;

        for (int page = 1; page <= safePages; page++) {
            List<TvSeries> popularSeries;
            try {
                popularSeries = tmdbClient.getPopularSeries(tmdbProperties.getLanguage(), page);
            } catch (TmdbException ex) {
                log.error("Failed to fetch popular TV series page {} from TMDB: {}", page, ex.getMessage(), ex);
                break;
            }

            for (TvSeries summary : popularSeries) {
                if (summary == null || summary.getId() <= 0) {
                    continue;
                }
                try {
                    TvSeriesDb details = tmdbClient.getSeriesDetails(summary.getId(), tmdbProperties.getLanguage());
                    if (details != null && upsertSeries(details)) {
                        processedCount++;
                    }
                } catch (TmdbException ex) {
                    log.warn("Failed to fetch TMDB series details for id={}: {}", summary.getId(), ex.getMessage());
                }
            }
        }

        log.info("TMDB series seed finished: {} series synced across {} page(s).", processedCount, safePages);
        return processedCount;
    }

    private boolean upsertSeries(TvSeriesDb details) {
        String title = TmdbMappingSupport.truncate(details.getName(), 255);
        if (title == null) {
            return false;
        }

        Integer releaseYear = TmdbMappingSupport.parseReleaseYear(details.getFirstAirDate());
        MediaItem mediaItem = seriesStore.findMediaItem(title, releaseYear).orElseGet(MediaItem::new);

        mediaItem.setTitle(title);
        mediaItem.setMediaType(MediaType.SERIES);
        mediaItem.setReleaseYear(releaseYear);
        mediaItem.setDescription(details.getOverview());
        mediaItem.setNationality(
                TmdbMappingSupport.resolveNationality(details.getProductionCountries(), details.getOriginCountry())
        );
        mediaItem.setCoverImageKey(
                TmdbMappingSupport.buildCoverImageUrl(tmdbProperties.getImageBaseUrl(), details.getPosterPath())
        );

        List<String> genreNames = TmdbMappingSupport.extractGenreNames(details.getGenres());
        Series savedSeries = seriesStore.saveOrUpdateSeries(
                mediaItem,
                details.getNumberOfSeasons(),
                details.getNumberOfEpisodes(),
                genreNames
        );

        if (tmdbProperties.getSeed().isIncludeEpisodes()) {
            seedEpisodes(details, savedSeries);
        }

        return true;
    }

    private void seedEpisodes(TvSeriesDb details, Series savedSeries) {
        List<TvSeason> seasons = details.getSeasons();
        if (seasons == null || seasons.isEmpty()) {
            return;
        }

        int maxSeasons = Math.max(0, tmdbProperties.getSeed().getMaxSeasonsPerSeries());
        int syncedSeasons = 0;

        for (TvSeason season : seasons) {
            if (maxSeasons > 0 && syncedSeasons >= maxSeasons) {
                break;
            }
            if (season == null || season.getSeasonNumber() == null || season.getSeasonNumber() <= 0) {
                continue;
            }

            try {
                TvSeasonDb seasonDetails = tmdbClient.getSeasonDetails(
                        details.getId(),
                        season.getSeasonNumber(),
                        tmdbProperties.getLanguage()
                );
                if (seasonDetails == null || seasonDetails.getEpisodes() == null) {
                    continue;
                }

                for (TvSeasonEpisode ep : seasonDetails.getEpisodes()) {
                    if (ep == null || ep.getEpisodeNumber() == null || ep.getEpisodeNumber() <= 0) {
                        continue;
                    }
                    Integer seasonNumber = ep.getSeasonNumber() != null && ep.getSeasonNumber() > 0
                            ? ep.getSeasonNumber()
                            : season.getSeasonNumber();
                    String epTitle = TmdbMappingSupport.truncate(ep.getName(), 255);
                    if (epTitle == null) {
                        epTitle = "Episode " + ep.getEpisodeNumber();
                    }
                    LocalDate releaseDate = TmdbMappingSupport.parseLocalDate(ep.getAirDate());
                    Integer durationMinutes = ep.getRuntime() != null && ep.getRuntime() > 0
                            ? ep.getRuntime()
                            : null;

                    seriesStore.saveOrUpdateEpisode(
                            savedSeries,
                            seasonNumber,
                            ep.getEpisodeNumber(),
                            epTitle,
                            ep.getOverview(),
                            releaseDate,
                            durationMinutes
                    );
                }
                syncedSeasons++;
            } catch (TmdbException ex) {
                log.warn(
                        "Failed to fetch TMDB season {} for series id={}: {}",
                        season.getSeasonNumber(),
                        details.getId(),
                        ex.getMessage()
                );
            }
        }
    }
}
