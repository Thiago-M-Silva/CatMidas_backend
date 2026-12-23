package com.example.catalogo.social.group;

import com.example.catalogo.media.item.MediaItem;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
        name = "group_media",
        indexes = {
                @Index(name = "idx_group_media_group_id", columnList = "group_id"),
                @Index(name = "idx_group_media_media_item_id", columnList = "media_item_id")
        }
)
@Getter
@Setter
@NoArgsConstructor
public class GroupMedia {

    @EmbeddedId
    private GroupMediaId id = new GroupMediaId();

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("groupId")
    @JoinColumn(name = "group_id", nullable = false, foreignKey = @ForeignKey(name = "fk_group_media_group"))
    private Group group;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("mediaItemId")
    @JoinColumn(name = "media_item_id", nullable = false, foreignKey = @ForeignKey(name = "fk_group_media_media_item"))
    private MediaItem mediaItem;

    public GroupMedia(Group group, MediaItem mediaItem) {
        this.group = group;
        this.mediaItem = mediaItem;
        this.id = new GroupMediaId(group.getId(), mediaItem.getId());
    }
}
