package com.example.catalogo.shared.googlebooks;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;

@ConfigurationProperties(prefix = "catmidas.google-books")
@Getter
@Setter
public class GoogleBooksProperties {

    private String apiKey = "";
    private boolean allowAnonymous = false;
    private String baseUrl = "https://www.googleapis.com/books/v1";
    private String language = "pt";
    private int connectTimeoutMs = 5000;
    private int readTimeoutMs = 10000;
    private Seed seed = new Seed();

    @Getter
    @Setter
    public static class Seed {
        private boolean enabled = true;
        private String cron = "0 30 3 * * *";
        private String zone = "America/Sao_Paulo";
        private List<String> queries = List.of("subject:fiction", "subject:fantasy", "subject:science fiction");
        private int pagesPerQuery = 1;
        private int maxResults = 20;
        private String orderBy = "relevance";
    }
}
