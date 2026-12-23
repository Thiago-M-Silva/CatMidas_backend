package com.example.catalogo.media.book;

import com.example.catalogo.media.item.MediaItem;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
        name = "books",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_books_isbn", columnNames = "isbn")
        }
)
@Getter
@Setter
@NoArgsConstructor
public class Book {

    @Id
    @Column(name = "media_item_id")
    private Long mediaItemId;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId
    @JoinColumn(name = "media_item_id", foreignKey = @ForeignKey(name = "fk_books_media_item"))
    private MediaItem mediaItem;

    @Column(name = "page_count")
    private Integer pageCount;

    @Column(name = "isbn", length = 20)
    private String isbn;
}
