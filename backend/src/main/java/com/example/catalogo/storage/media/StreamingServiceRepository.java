package com.example.catalogo.storage.media;

import com.example.catalogo.media.streaming.StreamingService;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StreamingServiceRepository extends JpaRepository<StreamingService, Long> {

    Optional<StreamingService> findByNameIgnoreCase(String name);
}
