package com.example.catalogo.storage.social;

import com.example.catalogo.social.post.PostMedia;
import com.example.catalogo.social.post.PostMediaId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostMediaRepository extends JpaRepository<PostMedia, PostMediaId> {

    List<PostMedia> findByIdPostId(Long postId);

    List<PostMedia> findByIdMediaItemId(Long mediaItemId);
}
