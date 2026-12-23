package com.example.catalogo.social.group;

import com.example.catalogo.media.person.Person;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
        name = "group_people",
        indexes = {
                @Index(name = "idx_group_people_group_id", columnList = "group_id"),
                @Index(name = "idx_group_people_person_id", columnList = "person_id")
        }
)
@Getter
@Setter
@NoArgsConstructor
public class GroupPerson {

    @EmbeddedId
    private GroupPersonId id = new GroupPersonId();

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("groupId")
    @JoinColumn(name = "group_id", nullable = false, foreignKey = @ForeignKey(name = "fk_group_people_group"))
    private Group group;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("personId")
    @JoinColumn(name = "person_id", nullable = false, foreignKey = @ForeignKey(name = "fk_group_people_person"))
    private Person person;

    public GroupPerson(Group group, Person person) {
        this.group = group;
        this.person = person;
        this.id = new GroupPersonId(group.getId(), person.getId());
    }
}
