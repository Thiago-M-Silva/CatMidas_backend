package com.example.catalogo.shared.googlebooks;

import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestClient;

import java.time.Duration;
import java.util.Collections;
import java.util.List;

@Component
public class GoogleBooksRestClientAdapter implements GoogleBooksClient {

    private final GoogleBooksProperties properties;
    private final RestClient restClient;

    public GoogleBooksRestClientAdapter(GoogleBooksProperties properties) {
        this.properties = properties;

        SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
        requestFactory.setConnectTimeout(Duration.ofMillis(Math.max(1000, properties.getConnectTimeoutMs())));
        requestFactory.setReadTimeout(Duration.ofMillis(Math.max(1000, properties.getReadTimeoutMs())));

        this.restClient = RestClient.builder()
                .baseUrl(properties.getBaseUrl())
                .requestFactory(requestFactory)
                .build();
    }

    @Override
    public boolean isConfigured() {
        return StringUtils.hasText(properties.getApiKey()) || properties.isAllowAnonymous();
    }

    @Override
    public List<GoogleBooksVolume> searchVolumes(
            String query,
            String language,
            int startIndex,
            int maxResults,
            String orderBy
    ) {
        if (!isConfigured()) {
            throw new IllegalStateException(
                    "Google Books API key is not configured (catmidas.google-books.api-key / GOOGLE_BOOKS_API_KEY)"
            );
        }

        int safeStartIndex = Math.max(0, startIndex);
        int safeMaxResults = Math.min(40, Math.max(1, maxResults));

        GoogleBooksVolumesResponse response = restClient.get()
                .uri(uriBuilder -> {
                    uriBuilder.path("/volumes")
                            .queryParam("q", query)
                            .queryParam("startIndex", safeStartIndex)
                            .queryParam("maxResults", safeMaxResults)
                            .queryParam("printType", "books");
                    if (StringUtils.hasText(language)) {
                        uriBuilder.queryParam("langRestrict", language.trim());
                    }
                    if (StringUtils.hasText(orderBy)) {
                        uriBuilder.queryParam("orderBy", orderBy.trim());
                    }
                    if (StringUtils.hasText(properties.getApiKey())) {
                        uriBuilder.queryParam("key", properties.getApiKey().trim());
                    }
                    return uriBuilder.build();
                })
                .retrieve()
                .body(GoogleBooksVolumesResponse.class);

        return response != null && response.items() != null
                ? response.items()
                : Collections.emptyList();
    }
}
