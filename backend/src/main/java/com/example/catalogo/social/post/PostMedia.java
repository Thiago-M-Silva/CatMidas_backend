package com.example.catalogo.social.post;

import com.example.catalogo.media.item.MediaItem;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
        name = "post_media",
        indexes = {
                @Index(name = "idx_post_media_post_id", columnList = "post_id"),
                @Index(name = "idx_post_media_media_item_id", columnList = "media_item_id")
        }
)
@Getter
@Setter
@NoArgsConstructor
public class PostMedia {

    @EmbeddedId
    private PostMediaId id = new PostMediaId();

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("postId")
    @JoinColumn(name = "post_id", nullable = false, foreignKey = @ForeignKey(name = "fk_post_media_post"))
    private Post post;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("mediaItemId")
    @JoinColumn(name = "media_item_id", nullable = false, foreignKey = @ForeignKey(name = "fk_post_media_media_item"))
    private MediaItem mediaItem;

    public PostMedia(Post post, MediaItem mediaItem) {
        this.post = post;
        this.mediaItem = mediaItem;
        this.id = new PostMediaId(post.getId(), mediaItem.getId());
    }
}
