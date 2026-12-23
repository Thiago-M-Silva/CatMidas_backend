package com.example.catalogo.storage.media;

import com.example.catalogo.media.genre.MediaGenre;
import com.example.catalogo.media.genre.MediaGenreId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MediaGenreRepository extends JpaRepository<MediaGenre, MediaGenreId> {

    List<MediaGenre> findByIdMediaItemId(Long mediaItemId);

    List<MediaGenre> findByIdGenreId(Long genreId);
}
