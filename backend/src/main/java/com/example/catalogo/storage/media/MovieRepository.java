package com.example.catalogo.storage.media;

import com.example.catalogo.media.movie.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}
