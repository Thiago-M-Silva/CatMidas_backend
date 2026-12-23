package com.example.catalogo.storage.social;

import com.example.catalogo.social.library.Rating;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RatingRepository extends JpaRepository<Rating, Long> {

    Optional<Rating> findByUserIdAndMediaItemId(Long userId, Long mediaItemId);

    List<Rating> findByMediaItemId(Long mediaItemId);

    List<Rating> findByUserId(Long userId);
}
