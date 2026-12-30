package com.example.catalogo.shared.googlebooks;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class GoogleBooksMappingSupport {

    private GoogleBooksMappingSupport() {
    }

    public static Integer parseReleaseYear(String publishedDate) {
        if (publishedDate == null || publishedDate.isBlank()) {
            return null;
        }
        String trimmed = publishedDate.trim();
        if (trimmed.length() >= 4) {
            try {
                return Integer.parseInt(trimmed.substring(0, 4));
            } catch (NumberFormatException ignored) {
                return null;
            }
        }
        return null;
    }

    public static String extractIsbn(List<GoogleBooksVolume.IndustryIdentifier> identifiers) {
        if (identifiers == null || identifiers.isEmpty()) {
            return null;
        }

        String isbn13 = findIdentifierByType(identifiers, "ISBN_13");
        if (isbn13 != null) {
            return truncate(isbn13, 20);
        }

        String isbn10 = findIdentifierByType(identifiers, "ISBN_10");
        if (isbn10 != null) {
            return truncate(isbn10, 20);
        }

        return null;
    }

    private static String findIdentifierByType(
            List<GoogleBooksVolume.IndustryIdentifier> identifiers,
            String expectedType
    ) {
        return identifiers.stream()
                .filter(Objects::nonNull)
                .filter(id -> expectedType.equalsIgnoreCase(id.type()))
                .map(GoogleBooksVolume.IndustryIdentifier::identifier)
                .filter(val -> val != null && !val.isBlank())
                .map(val -> val.replaceAll("\\s+", ""))
                .findFirst()
                .orElse(null);
    }

    public static String resolveCoverImageUrl(GoogleBooksVolume.ImageLinks imageLinks) {
        if (imageLinks == null) {
            return null;
        }
        String candidate = imageLinks.thumbnail() != null && !imageLinks.thumbnail().isBlank()
                ? imageLinks.thumbnail()
                : imageLinks.smallThumbnail();
        if (candidate == null || candidate.isBlank()) {
            return null;
        }
        String normalized = candidate.trim();
        if (normalized.startsWith("http://")) {
            normalized = "https://" + normalized.substring("http://".length());
        }
        return truncate(normalized, 500);
    }

    public static List<String> extractGenreNames(List<String> categories) {
        if (categories == null || categories.isEmpty()) {
            return Collections.emptyList();
        }
        return categories.stream()
                .filter(Objects::nonNull)
                .flatMap(category -> Arrays.stream(category.split("/")))
                .map(String::trim)
                .filter(name -> !name.isEmpty())
                .map(name -> truncate(name, 100))
                .distinct()
                .toList();
    }

    public static List<String> extractAuthorNames(List<String> authors) {
        if (authors == null || authors.isEmpty()) {
            return Collections.emptyList();
        }
        return authors.stream()
                .filter(Objects::nonNull)
                .map(String::trim)
                .filter(name -> !name.isEmpty())
                .map(name -> truncate(name, 255))
                .distinct()
                .toList();
    }

    public static String truncate(String value, int maxLength) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        if (trimmed.isEmpty()) {
            return null;
        }
        return trimmed.length() <= maxLength ? trimmed : trimmed.substring(0, maxLength);
    }
}
