package com.example.catalogo.media.movie;

import com.example.catalogo.media.item.MediaItem;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "movies")
@Getter
@Setter
@NoArgsConstructor
public class Movie {

    @Id
    @Column(name = "media_item_id")
    private Long mediaItemId;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId
    @JoinColumn(name = "media_item_id", foreignKey = @ForeignKey(name = "fk_movies_media_item"))
    private MediaItem mediaItem;

    @Column(name = "duration_minutes", nullable = false)
    private Integer durationMinutes;
}
