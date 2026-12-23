package com.example.catalogo.media.item;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(
        name = "media_items",
        indexes = {
                @Index(name = "idx_media_items_title", columnList = "title"),
                @Index(name = "idx_media_items_media_type", columnList = "media_type"),
                @Index(name = "idx_media_items_release_year", columnList = "release_year")
        }
)
@Getter
@Setter
@NoArgsConstructor
public class MediaItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "title", nullable = false, length = 255)
    private String title;

    @Enumerated(EnumType.STRING)
    @Column(name = "media_type", nullable = false, length = 30)
    private MediaType mediaType;

    @Column(name = "release_year")
    private Integer releaseYear;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "nationality", length = 100)
    private String nationality;

    @Column(name = "cover_image_key", length = 500)
    private String coverImageKey;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    @PrePersist
    protected void onCreate() {
        Instant now = Instant.now();
        if (this.createdAt == null) {
            this.createdAt = now;
        }
        if (this.updatedAt == null) {
            this.updatedAt = now;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = Instant.now();
    }
}
