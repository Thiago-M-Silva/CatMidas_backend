package com.example.catalogo.storage.social;

import com.example.catalogo.social.post.Reaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ReactionRepository extends JpaRepository<Reaction, Long> {

    List<Reaction> findByPostId(Long postId);

    Optional<Reaction> findByPostIdAndUserId(Long postId, Long userId);
}
