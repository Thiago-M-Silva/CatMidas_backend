package com.example.catalogo.storage.media;

import com.example.catalogo.media.song.Song;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SongRepository extends JpaRepository<Song, Long> {
}
