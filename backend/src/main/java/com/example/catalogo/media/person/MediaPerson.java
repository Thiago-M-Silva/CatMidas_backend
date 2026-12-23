package com.example.catalogo.media.person;

import com.example.catalogo.media.item.MediaItem;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
        name = "media_people",
        indexes = {
                @Index(name = "idx_media_people_media_item_id", columnList = "media_item_id"),
                @Index(name = "idx_media_people_person_id", columnList = "person_id")
        }
)
@Getter
@Setter
@NoArgsConstructor
public class MediaPerson {

    @EmbeddedId
    private MediaPersonId id = new MediaPersonId();

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("mediaItemId")
    @JoinColumn(name = "media_item_id", nullable = false, foreignKey = @ForeignKey(name = "fk_media_people_media_item"))
    private MediaItem mediaItem;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("personId")
    @JoinColumn(name = "person_id", nullable = false, foreignKey = @ForeignKey(name = "fk_media_people_person"))
    private Person person;

    public MediaPerson(MediaItem mediaItem, Person person, String role) {
        this.mediaItem = mediaItem;
        this.person = person;
        this.id = new MediaPersonId(mediaItem.getId(), person.getId(), role);
    }
}
