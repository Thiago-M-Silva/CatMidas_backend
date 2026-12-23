package com.example.catalogo.media.series;

import com.example.catalogo.media.item.MediaItem;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "series")
@Getter
@Setter
@NoArgsConstructor
public class Series {

    @Id
    @Column(name = "media_item_id")
    private Long mediaItemId;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId
    @JoinColumn(name = "media_item_id", foreignKey = @ForeignKey(name = "fk_series_media_item"))
    private MediaItem mediaItem;

    @Column(name = "total_seasons")
    private Integer totalSeasons;

    @Column(name = "total_episodes")
    private Integer totalEpisodes;

    @OneToMany(mappedBy = "series", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Episode> episodes = new ArrayList<>();
}
