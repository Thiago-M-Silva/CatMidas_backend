package com.example.catalogo.media.streaming;

import com.example.catalogo.media.item.MediaItem;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
        name = "media_availability",
        indexes = {
                @Index(name = "idx_media_availability_media_item_id", columnList = "media_item_id"),
                @Index(name = "idx_media_availability_streaming_service_id", columnList = "streaming_service_id")
        }
)
@Getter
@Setter
@NoArgsConstructor
public class MediaAvailability {

    @EmbeddedId
    private MediaAvailabilityId id = new MediaAvailabilityId();

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("mediaItemId")
    @JoinColumn(
            name = "media_item_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_media_availability_media_item")
    )
    private MediaItem mediaItem;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("streamingServiceId")
    @JoinColumn(
            name = "streaming_service_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_media_availability_streaming_service")
    )
    private StreamingService streamingService;

    @Column(name = "url", length = 500)
    private String url;

    public MediaAvailability(MediaItem mediaItem, StreamingService streamingService, String url) {
        this.mediaItem = mediaItem;
        this.streamingService = streamingService;
        this.url = url;
        this.id = new MediaAvailabilityId(mediaItem.getId(), streamingService.getId());
    }
}
