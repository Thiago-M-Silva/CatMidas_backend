package com.example.catalogo.storage.media;

import com.example.catalogo.media.game.Game;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GameRepository extends JpaRepository<Game, Long> {
}
