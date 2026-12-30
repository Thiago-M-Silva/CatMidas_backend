package com.example.catalogo.media.seed;

import com.example.catalogo.media.book.BookService;
import com.example.catalogo.shared.googlebooks.GoogleBooksClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(prefix = "catmidas.google-books.seed", name = "enabled", havingValue = "true", matchIfMissing = true)
public class GoogleBooksSeedScheduler {

    private static final Logger log = LoggerFactory.getLogger(GoogleBooksSeedScheduler.class);

    private final BookService bookService;
    private final GoogleBooksClient googleBooksClient;

    public GoogleBooksSeedScheduler(BookService bookService, GoogleBooksClient googleBooksClient) {
        this.bookService = bookService;
        this.googleBooksClient = googleBooksClient;
    }

    @Scheduled(
            cron = "${catmidas.google-books.seed.cron:0 30 3 * * *}",
            zone = "${catmidas.google-books.seed.zone:America/Sao_Paulo}"
    )
    public void seedBooks() {
        if (!googleBooksClient.isConfigured()) {
            log.warn("Scheduled Google Books seed skipped because GOOGLE_BOOKS_API_KEY is not configured.");
            return;
        }

        log.info("Starting scheduled Google Books seed...");
        int booksSynced = bookService.seedBooks();
        log.info("Scheduled Google Books seed completed: {} books synced.", booksSynced);
    }
}
