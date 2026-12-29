package com.example.catalogo.storage.media;

import com.example.catalogo.media.genre.Genre;
import com.example.catalogo.media.genre.MediaGenre;
import com.example.catalogo.media.genre.MediaGenreId;
import com.example.catalogo.media.item.MediaItem;
import com.example.catalogo.media.item.MediaType;
import com.example.catalogo.media.series.Episode;
import com.example.catalogo.media.series.Series;
import com.example.catalogo.media.series.SeriesStore;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Component
class SeriesStoreAdapter implements SeriesStore {

    private final MediaItemRepository mediaItemRepository;
    private final SeriesRepository seriesRepository;
    private final EpisodeRepository episodeRepository;
    private final GenreRepository genreRepository;
    private final MediaGenreRepository mediaGenreRepository;

    SeriesStoreAdapter(
            MediaItemRepository mediaItemRepository,
            SeriesRepository seriesRepository,
            EpisodeRepository episodeRepository,
            GenreRepository genreRepository,
            MediaGenreRepository mediaGenreRepository
    ) {
        this.mediaItemRepository = mediaItemRepository;
        this.seriesRepository = seriesRepository;
        this.episodeRepository = episodeRepository;
        this.genreRepository = genreRepository;
        this.mediaGenreRepository = mediaGenreRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MediaItem> findMediaItem(String title, Integer releaseYear) {
        if (releaseYear != null) {
            return mediaItemRepository.findFirstByTitleIgnoreCaseAndMediaTypeAndReleaseYear(
                    title, MediaType.SERIES, releaseYear
            );
        }
        return mediaItemRepository.findFirstByTitleIgnoreCaseAndMediaType(title, MediaType.SERIES);
    }

    @Override
    @Transactional
    public Series saveOrUpdateSeries(
            MediaItem mediaItem,
            Integer totalSeasons,
            Integer totalEpisodes,
            List<String> genreNames
    ) {
        MediaItem savedItem = mediaItemRepository.save(mediaItem);

        Series series = seriesRepository.findById(savedItem.getId()).orElseGet(() -> {
            Series created = new Series();
            created.setMediaItem(savedItem);
            return created;
        });
        series.setTotalSeasons(totalSeasons);
        series.setTotalEpisodes(totalEpisodes);
        Series savedSeries = seriesRepository.save(series);

        linkGenres(savedItem, genreNames);
        return savedSeries;
    }

    @Override
    @Transactional
    public Episode saveOrUpdateEpisode(
            Series series,
            Integer seasonNumber,
            Integer episodeNumber,
            String title,
            String description,
            LocalDate releaseDate,
            Integer durationMinutes
    ) {
        Series managedSeries = seriesRepository.getReferenceById(series.getMediaItemId());
        Episode episode = episodeRepository
                .findBySeriesMediaItemIdAndSeasonNumberAndEpisodeNumber(
                        series.getMediaItemId(),
                        seasonNumber,
                        episodeNumber
                )
                .orElseGet(() -> {
                    Episode created = new Episode();
                    created.setSeries(managedSeries);
                    created.setSeasonNumber(seasonNumber);
                    created.setEpisodeNumber(episodeNumber);
                    return created;
                });

        episode.setTitle(title);
        episode.setDescription(description);
        episode.setReleaseDate(releaseDate);
        episode.setDurationMinutes(durationMinutes);
        return episodeRepository.save(episode);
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
}
