package com.example.catalogo.shared.tmdb;

import uk.co.conoregan.themoviedbapi.model.core.Genre;
import uk.co.conoregan.themoviedbapi.model.core.ProductionCountry;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class TmdbMappingSupport {

    private TmdbMappingSupport() {
    }

    public static Integer parseReleaseYear(String dateValue) {
        LocalDate date = parseLocalDate(dateValue);
        if (date != null) {
            return date.getYear();
        }
        if (dateValue != null && dateValue.length() >= 4) {
            try {
                return Integer.parseInt(dateValue.substring(0, 4));
            } catch (NumberFormatException ignored) {
                return null;
            }
        }
        return null;
    }

    public static LocalDate parseLocalDate(String dateValue) {
        if (dateValue == null || dateValue.isBlank()) {
            return null;
        }
        try {
            return LocalDate.parse(dateValue.trim());
        } catch (DateTimeParseException ignored) {
            return null;
        }
    }

    public static String resolveNationality(List<ProductionCountry> productionCountries, List<String> originCountries) {
        if (productionCountries != null && !productionCountries.isEmpty()) {
            ProductionCountry first = productionCountries.getFirst();
            if (first != null && first.getName() != null && !first.getName().isBlank()) {
                return truncate(first.getName().trim(), 100);
            }
            if (first != null && first.getIsoCode() != null && !first.getIsoCode().isBlank()) {
                return truncate(first.getIsoCode().trim(), 100);
            }
        }
        if (originCountries != null && !originCountries.isEmpty()) {
            String first = originCountries.getFirst();
            if (first != null && !first.isBlank()) {
                return truncate(first.trim(), 100);
            }
        }
        return null;
    }

    public static String buildCoverImageUrl(String imageBaseUrl, String posterPath) {
        if (posterPath == null || posterPath.isBlank()) {
            return null;
        }
        String trimmedPath = posterPath.trim();
        if (trimmedPath.startsWith("http://") || trimmedPath.startsWith("https://")) {
            return truncate(trimmedPath, 500);
        }
        String base = imageBaseUrl != null ? imageBaseUrl.trim() : "";
        if (base.endsWith("/") && trimmedPath.startsWith("/")) {
            return truncate(base + trimmedPath.substring(1), 500);
        }
        return truncate(base + trimmedPath, 500);
    }

    public static List<String> extractGenreNames(List<Genre> genres) {
        if (genres == null || genres.isEmpty()) {
            return Collections.emptyList();
        }
        return genres.stream()
                .filter(Objects::nonNull)
                .map(Genre::getName)
                .filter(name -> name != null && !name.isBlank())
                .map(String::trim)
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
