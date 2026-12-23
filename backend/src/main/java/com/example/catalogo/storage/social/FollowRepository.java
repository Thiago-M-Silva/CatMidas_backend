package com.example.catalogo.storage.social;

import com.example.catalogo.social.follow.Follow;
import com.example.catalogo.social.follow.FollowId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FollowRepository extends JpaRepository<Follow, FollowId> {

    List<Follow> findByIdFollowerId(Long followerId);

    List<Follow> findByIdFollowedId(Long followedId);
}
