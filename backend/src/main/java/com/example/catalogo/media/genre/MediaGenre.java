package com.example.catalogo.media.genre;

import com.example.catalogo.media.item.MediaItem;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
        name = "media_genres",
        indexes = {
                @Index(name = "idx_media_genres_media_item_id", columnList = "media_item_id"),
                @Index(name = "idx_media_genres_genre_id", columnList = "genre_id")
        }
)
@Getter
@Setter
@NoArgsConstructor
public class MediaGenre {

    @EmbeddedId
    private MediaGenreId id = new MediaGenreId();

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("mediaItemId")
    @JoinColumn(name = "media_item_id", nullable = false, foreignKey = @ForeignKey(name = "fk_media_genres_media_item"))
    private MediaItem mediaItem;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("genreId")
    @JoinColumn(name = "genre_id", nullable = false, foreignKey = @ForeignKey(name = "fk_media_genres_genre"))
    private Genre genre;

    public MediaGenre(MediaItem mediaItem, Genre genre) {
        this.mediaItem = mediaItem;
        this.genre = genre;
        this.id = new MediaGenreId(mediaItem.getId(), genre.getId());
    }
}
