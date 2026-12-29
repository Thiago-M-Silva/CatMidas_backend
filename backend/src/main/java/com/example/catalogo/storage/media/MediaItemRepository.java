package com.example.catalogo.storage.media;

import com.example.catalogo.media.item.MediaItem;
import com.example.catalogo.media.item.MediaType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MediaItemRepository extends JpaRepository<MediaItem, Long> {

    List<MediaItem> findByMediaType(MediaType mediaType);

    List<MediaItem> findByTitleContainingIgnoreCase(String title);

    List<MediaItem> findByReleaseYear(Integer releaseYear);

    Optional<MediaItem> findFirstByTitleIgnoreCaseAndMediaTypeAndReleaseYear(
            String title,
            MediaType mediaType,
            Integer releaseYear
    );

    Optional<MediaItem> findFirstByTitleIgnoreCaseAndMediaType(String title, MediaType mediaType);
}
