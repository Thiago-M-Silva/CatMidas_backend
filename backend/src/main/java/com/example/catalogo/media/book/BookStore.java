package com.example.catalogo.media.book;

import com.example.catalogo.media.item.MediaItem;

import java.util.List;
import java.util.Optional;

public interface BookStore {

    Optional<MediaItem> findMediaItemByIsbn(String isbn);

    Optional<MediaItem> findMediaItem(String title, Integer releaseYear);

    Book saveOrUpdateBook(
            MediaItem mediaItem,
            Integer pageCount,
            String isbn,
            List<String> genreNames,
            List<String> authorNames
    );
}
