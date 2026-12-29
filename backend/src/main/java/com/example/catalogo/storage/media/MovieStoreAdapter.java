package com.example.catalogo.storage.media;

import com.example.catalogo.media.genre.Genre;
import com.example.catalogo.media.genre.MediaGenre;
import com.example.catalogo.media.genre.MediaGenreId;
import com.example.catalogo.media.item.MediaItem;
import com.example.catalogo.media.item.MediaType;
import com.example.catalogo.media.movie.Movie;
import com.example.catalogo.media.movie.MovieStore;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Component
class MovieStoreAdapter implements MovieStore {

    private final MediaItemRepository mediaItemRepository;
    private final MovieRepository movieRepository;
    private final GenreRepository genreRepository;
    private final MediaGenreRepository mediaGenreRepository;

    MovieStoreAdapter(
            MediaItemRepository mediaItemRepository,
            MovieRepository movieRepository,
            GenreRepository genreRepository,
            MediaGenreRepository mediaGenreRepository
    ) {
        this.mediaItemRepository = mediaItemRepository;
        this.movieRepository = movieRepository;
        this.genreRepository = genreRepository;
        this.mediaGenreRepository = mediaGenreRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MediaItem> findMediaItem(String title, Integer releaseYear) {
        if (releaseYear != null) {
            return mediaItemRepository.findFirstByTitleIgnoreCaseAndMediaTypeAndReleaseYear(
                    title, MediaType.MOVIE, releaseYear
            );
        }
        return mediaItemRepository.findFirstByTitleIgnoreCaseAndMediaType(title, MediaType.MOVIE);
    }

    @Override
    @Transactional
    public Movie saveOrUpdateMovie(MediaItem mediaItem, Integer durationMinutes, List<String> genreNames) {
        MediaItem savedItem = mediaItemRepository.save(mediaItem);

        Movie movie = movieRepository.findById(savedItem.getId()).orElseGet(() -> {
            Movie created = new Movie();
            created.setMediaItem(savedItem);
            return created;
        });
        movie.setDurationMinutes(durationMinutes != null ? durationMinutes : 0);
        Movie savedMovie = movieRepository.save(movie);

        linkGenres(savedItem, genreNames);
        return savedMovie;
    }

    private void linkGenres(MediaItem mediaItem, List<String> genreNames) {
        if (genreNames == null || genreNames.isEmpty()) {
            return;
        }
        for (String rawName : genreNames) {
            if (rawName == null || rawName.isBlank()) {
                continue;
            }
            String normalized = rawName.trim();
            if (normalized.length() > 100) {
                normalized = normalized.substring(0, 100);
            }
            final String genreName = normalized;
            Genre genre = genreRepository.findByNameIgnoreCase(genreName)
                    .orElseGet(() -> genreRepository.save(new Genre(genreName)));

            MediaGenreId linkId = new MediaGenreId(mediaItem.getId(), genre.getId());
            if (!mediaGenreRepository.existsById(linkId)) {
                mediaGenreRepository.save(new MediaGenre(mediaItem, genre));
            }
        }
    }
}
