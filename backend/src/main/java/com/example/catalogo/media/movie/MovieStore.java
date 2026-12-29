package com.example.catalogo.media.movie;

import com.example.catalogo.media.item.MediaItem;

import java.util.List;
import java.util.Optional;

public interface MovieStore {

    Optional<MediaItem> findMediaItem(String title, Integer releaseYear);

    Movie saveOrUpdateMovie(MediaItem mediaItem, Integer durationMinutes, List<String> genreNames);
}
