package com.example.catalogo.social.group;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class GroupMediaId implements Serializable {

    @Column(name = "group_id")
    private Long groupId;

    @Column(name = "media_item_id")
    private Long mediaItemId;
}
