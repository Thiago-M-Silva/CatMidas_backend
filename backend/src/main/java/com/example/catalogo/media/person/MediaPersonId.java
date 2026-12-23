package com.example.catalogo.media.person;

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
public class MediaPersonId implements Serializable {

    @Column(name = "media_item_id")
    private Long mediaItemId;

    @Column(name = "person_id")
    private Long personId;

    @Column(name = "role", nullable = false, length = 50)
    private String role;
}
