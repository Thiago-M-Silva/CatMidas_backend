package com.example.catalogo.shared.googlebooks;

import java.util.List;

public interface GoogleBooksClient {

    boolean isConfigured();

    List<GoogleBooksVolume> searchVolumes(
            String query,
            String language,
            int startIndex,
            int maxResults,
            String orderBy
    );
}
