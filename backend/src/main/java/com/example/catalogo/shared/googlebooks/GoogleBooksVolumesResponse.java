package com.example.catalogo.shared.googlebooks;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record GoogleBooksVolumesResponse(
        Integer totalItems,
        List<GoogleBooksVolume> items
) {
}
