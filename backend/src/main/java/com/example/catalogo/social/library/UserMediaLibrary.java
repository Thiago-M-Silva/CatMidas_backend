package com.example.catalogo.social.library;

import com.example.catalogo.authentication.model.User;
import com.example.catalogo.media.item.MediaItem;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(
        name = "user_media_library",
        indexes = {
                @Index(name = "idx_user_media_library_user_id", columnList = "user_id"),
                @Index(name = "idx_user_media_library_media_item_id", columnList = "media_item_id")
        }
)
@Getter
@Setter
@NoArgsConstructor
public class UserMediaLibrary {

    @EmbeddedId
    private UserMediaLibraryId id = new UserMediaLibraryId();

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("userId")
    @JoinColumn(name = "user_id", nullable = false, foreignKey = @ForeignKey(name = "fk_user_media_library_user"))
    private User user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("mediaItemId")
    @JoinColumn(
            name = "media_item_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_user_media_library_media_item")
    )
    private MediaItem mediaItem;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 30)
    private LibraryStatus status;

    @Column(name = "personal_rating", precision = 3, scale = 1)
    private BigDecimal personalRating;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    public UserMediaLibrary(User user, MediaItem mediaItem, LibraryStatus status) {
        this.user = user;
        this.mediaItem = mediaItem;
        this.status = status;
        this.id = new UserMediaLibraryId(user.getId(), mediaItem.getId());
    }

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
