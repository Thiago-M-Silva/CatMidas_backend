package com.example.catalogo.media.series;

import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(
        name = "episodes",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_episodes_series_season_episode",
                        columnNames = {"series_id", "season_number", "episode_number"}
                )
        },
        indexes = {
                @Index(
                        name = "idx_episodes_series_season_episode",
                        columnList = "series_id, season_number, episode_number"
                )
        },
        check = {
                @CheckConstraint(name = "chk_episodes_season_positive", constraint = "season_number > 0"),
                @CheckConstraint(name = "chk_episodes_number_positive", constraint = "episode_number > 0"),
                @CheckConstraint(
                        name = "chk_episodes_duration_positive",
                        constraint = "duration_minutes IS NULL OR duration_minutes > 0"
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
public class Episode {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "series_id", nullable = false, foreignKey = @ForeignKey(name = "fk_episodes_series"))
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Series series;

    @Positive
    @Column(name = "season_number", nullable = false)
    private Integer seasonNumber;

    @Positive
    @Column(name = "episode_number", nullable = false)
    private Integer episodeNumber;

    @Column(name = "title", nullable = false, length = 255)
    private String title;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "release_date")
    private LocalDate releaseDate;

    @Positive
    @Column(name = "duration_minutes")
    private Integer durationMinutes;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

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
