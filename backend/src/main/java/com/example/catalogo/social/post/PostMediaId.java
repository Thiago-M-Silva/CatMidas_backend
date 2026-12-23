package com.example.catalogo.social.post;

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
public class PostMediaId implements Serializable {

    @Column(name = "post_id")
    private Long postId;

    @Column(name = "media_item_id")
    private Long mediaItemId;
}
