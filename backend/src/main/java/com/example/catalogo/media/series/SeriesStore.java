package com.example.catalogo.media.series;

import com.example.catalogo.media.item.MediaItem;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SeriesStore {

    Optional<MediaItem> findMediaItem(String title, Integer releaseYear);

    Series saveOrUpdateSeries(MediaItem mediaItem, Integer totalSeasons, Integer totalEpisodes, List<String> genreNames);

    Episode saveOrUpdateEpisode(
            Series series,
            Integer seasonNumber,
            Integer episodeNumber,
            String title,
            String description,
            LocalDate releaseDate,
            Integer durationMinutes
    );
}
