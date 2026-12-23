package com.example.catalogo.storage.media;

import com.example.catalogo.media.person.MediaPerson;
import com.example.catalogo.media.person.MediaPersonId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MediaPersonRepository extends JpaRepository<MediaPerson, MediaPersonId> {

    List<MediaPerson> findByIdMediaItemId(Long mediaItemId);

    List<MediaPerson> findByIdPersonId(Long personId);
}
