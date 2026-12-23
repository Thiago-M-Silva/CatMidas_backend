package com.example.catalogo.media.streaming;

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
public class MediaAvailabilityId implements Serializable {

    @Column(name = "media_item_id")
    private Long mediaItemId;

    @Column(name = "streaming_service_id")
    private Long streamingServiceId;
}
