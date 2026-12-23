package com.example.catalogo.storage.media;

import com.example.catalogo.media.series.Series;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SeriesRepository extends JpaRepository<Series, Long> {
}
