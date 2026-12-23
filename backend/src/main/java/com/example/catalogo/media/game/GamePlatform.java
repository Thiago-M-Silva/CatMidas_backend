package com.example.catalogo.media.game;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(
        name = "game_platforms",
        indexes = {
                @Index(name = "idx_game_platforms_platform_id", columnList = "platform_id")
        }
)
@Getter
@Setter
@NoArgsConstructor
public class GamePlatform {

    @EmbeddedId
    private GamePlatformId id = new GamePlatformId();

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("gameId")
    @JoinColumn(name = "game_id", nullable = false, foreignKey = @ForeignKey(name = "fk_game_platforms_game"))
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Game game;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("platformId")
    @JoinColumn(name = "platform_id", nullable = false, foreignKey = @ForeignKey(name = "fk_game_platforms_platform"))
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Platform platform;

    @Column(name = "release_date")
    private LocalDate releaseDate;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    public GamePlatform(Game game, Platform platform, LocalDate releaseDate) {
        this.game = game;
        this.platform = platform;
        this.releaseDate = releaseDate;
        this.id = new GamePlatformId(game.getMediaItemId(), platform.getId());
    }

    @PrePersist
    protected void onCreate() {
        if (this.createdAt == null) {
            this.createdAt = Instant.now();
        }
    }
}
