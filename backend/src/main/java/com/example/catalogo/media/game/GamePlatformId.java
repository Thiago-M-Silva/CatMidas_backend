package com.example.catalogo.media.game;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class GamePlatformId implements Serializable {

    @Column(name = "game_id")
    private Long gameId;

    @Column(name = "platform_id")
    private Long platformId;
}
