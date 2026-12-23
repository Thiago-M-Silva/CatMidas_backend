package com.example.catalogo.media.song;

import com.example.catalogo.media.item.MediaItem;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "songs")
@Getter
@Setter
@NoArgsConstructor
public class Song {

    @Id
    @Column(name = "media_item_id")
    private Long mediaItemId;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId
    @JoinColumn(name = "media_item_id", foreignKey = @ForeignKey(name = "fk_songs_media_item"))
    private MediaItem mediaItem;

    @Column(name = "duration_seconds", nullable = false)
    private Integer durationSeconds;

    @Column(name = "studio", length = 255)
    private String studio;

    @Column(name = "producer", length = 255)
    private String producer;
}
