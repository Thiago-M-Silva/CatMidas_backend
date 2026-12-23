package com.example.catalogo.storage.media;

import com.example.catalogo.media.streaming.MediaAvailability;
import com.example.catalogo.media.streaming.MediaAvailabilityId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MediaAvailabilityRepository extends JpaRepository<MediaAvailability, MediaAvailabilityId> {

    List<MediaAvailability> findByIdMediaItemId(Long mediaItemId);

    List<MediaAvailability> findByIdStreamingServiceId(Long streamingServiceId);
}
