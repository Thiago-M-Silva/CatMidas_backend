package com.example.catalogo.storage.media;

import com.example.catalogo.media.game.GamePlatform;
import com.example.catalogo.media.game.GamePlatformId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GamePlatformRepository extends JpaRepository<GamePlatform, GamePlatformId> {

    List<GamePlatform> findByIdGameId(Long gameId);

    List<GamePlatform> findByIdPlatformId(Long platformId);
}
