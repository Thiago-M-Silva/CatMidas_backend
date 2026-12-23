package com.example.catalogo.media.game;

import com.example.catalogo.media.item.MediaItem;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "games")
@Getter
@Setter
@NoArgsConstructor
public class Game {

    @Id
    @Column(name = "media_item_id")
    private Long mediaItemId;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId
    @JoinColumn(name = "media_item_id", foreignKey = @ForeignKey(name = "fk_games_media_item"))
    private MediaItem mediaItem;

    @Column(name = "developer", length = 255)
    private String developer;

    @Column(name = "publisher", length = 255)
    private String publisher;
}
