package com.example.catalogo.storage.media;

import com.example.catalogo.media.series.Episode;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EpisodeRepository extends JpaRepository<Episode, Long> {

    List<Episode> findBySeriesMediaItemIdOrderBySeasonNumberAscEpisodeNumberAsc(Long seriesId);

    Optional<Episode> findBySeriesMediaItemIdAndSeasonNumberAndEpisodeNumber(
            Long seriesId,
            Integer seasonNumber,
            Integer episodeNumber
    );
}
