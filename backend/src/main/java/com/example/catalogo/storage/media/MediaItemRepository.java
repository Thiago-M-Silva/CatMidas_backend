package com.example.catalogo.storage.media;

import com.example.catalogo.media.item.MediaItem;
import com.example.catalogo.media.item.MediaType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MediaItemRepository extends JpaRepository<MediaItem, Long> {

    List<MediaItem> findByMediaType(MediaType mediaType);

    List<MediaItem> findByTitleContainingIgnoreCase(String title);

    List<MediaItem> findByReleaseYear(Integer releaseYear);
}
