package com.example.catalogo.media.book;

import com.example.catalogo.media.item.MediaItem;
import com.example.catalogo.media.item.MediaType;
import com.example.catalogo.shared.googlebooks.GoogleBooksClient;
import com.example.catalogo.shared.googlebooks.GoogleBooksMappingSupport;
import com.example.catalogo.shared.googlebooks.GoogleBooksProperties;
import com.example.catalogo.shared.googlebooks.GoogleBooksVolume;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;

import java.util.List;

@Service
public class BookService {

    private static final Logger log = LoggerFactory.getLogger(BookService.class);

    private final GoogleBooksClient googleBooksClient;
    private final GoogleBooksProperties googleBooksProperties;
    private final BookStore bookStore;

    public BookService(
            GoogleBooksClient googleBooksClient,
            GoogleBooksProperties googleBooksProperties,
            BookStore bookStore
    ) {
        this.googleBooksClient = googleBooksClient;
        this.googleBooksProperties = googleBooksProperties;
        this.bookStore = bookStore;
    }

    public int seedBooks() {
        GoogleBooksProperties.Seed seed = googleBooksProperties.getSeed();
        return seedBooks(seed.getQueries(), seed.getPagesPerQuery());
    }

    public int seedBooks(List<String> queries, int pagesPerQuery) {
        if (!googleBooksClient.isConfigured()) {
            log.warn("Skipping Google Books seed: catmidas.google-books.api-key (GOOGLE_BOOKS_API_KEY) is not configured.");
            return 0;
        }
        if (queries == null || queries.isEmpty()) {
            log.warn("Skipping Google Books seed: no search queries configured.");
            return 0;
        }

        int safePages = Math.max(1, pagesPerQuery);
        int maxResults = Math.min(40, Math.max(1, googleBooksProperties.getSeed().getMaxResults()));
        String language = googleBooksProperties.getLanguage();
        String orderBy = googleBooksProperties.getSeed().getOrderBy();

        int processedCount = 0;

        for (String rawQuery : queries) {
            if (rawQuery == null || rawQuery.isBlank()) {
                continue;
            }
            String query = rawQuery.trim();

            for (int page = 0; page < safePages; page++) {
                int startIndex = page * maxResults;
                List<GoogleBooksVolume> volumes;
                try {
                    volumes = googleBooksClient.searchVolumes(query, language, startIndex, maxResults, orderBy);
                } catch (RestClientException ex) {
                    log.error(
                            "Failed to fetch Google Books volumes for query='{}' startIndex={}: {}",
                            query, startIndex, ex.getMessage(), ex
                    );
                    break;
                }

                if (volumes == null || volumes.isEmpty()) {
                    break;
                }

                for (GoogleBooksVolume volume : volumes) {
                    if (volume == null || volume.volumeInfo() == null) {
                        continue;
                    }
                    if (upsertBook(volume.volumeInfo())) {
                        processedCount++;
                    }
                }
            }
        }

        log.info("Google Books seed finished: {} books synced across {} query(ies).", processedCount, queries.size());
        return processedCount;
    }

    private boolean upsertBook(GoogleBooksVolume.VolumeInfo info) {
        String title = GoogleBooksMappingSupport.truncate(info.title(), 255);
        if (title == null) {
            return false;
        }

        Integer releaseYear = GoogleBooksMappingSupport.parseReleaseYear(info.publishedDate());
        String isbn = GoogleBooksMappingSupport.extractIsbn(info.industryIdentifiers());

        MediaItem mediaItem = resolveExistingMediaItem(isbn, title, releaseYear);
        mediaItem.setTitle(title);
        mediaItem.setMediaType(MediaType.BOOK);
        mediaItem.setReleaseYear(releaseYear);
        mediaItem.setDescription(info.description());
        mediaItem.setCoverImageKey(GoogleBooksMappingSupport.resolveCoverImageUrl(info.imageLinks()));

        Integer pageCount = info.pageCount() != null && info.pageCount() > 0 ? info.pageCount() : null;
        List<String> genreNames = GoogleBooksMappingSupport.extractGenreNames(info.categories());
        List<String> authorNames = GoogleBooksMappingSupport.extractAuthorNames(info.authors());

        bookStore.saveOrUpdateBook(mediaItem, pageCount, isbn, genreNames, authorNames);
        return true;
    }

    private MediaItem resolveExistingMediaItem(String isbn, String title, Integer releaseYear) {
        if (isbn != null) {
            MediaItem fromIsbn = bookStore.findMediaItemByIsbn(isbn).orElse(null);
            if (fromIsbn != null) {
                return fromIsbn;
            }
        }
        return bookStore.findMediaItem(title, releaseYear).orElseGet(MediaItem::new);
    }
}
