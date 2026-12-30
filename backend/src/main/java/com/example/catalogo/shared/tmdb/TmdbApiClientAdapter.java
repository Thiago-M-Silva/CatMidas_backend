package com.example.catalogo.shared.tmdb;

import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import uk.co.conoregan.themoviedbapi.TmdbApi;
import uk.co.conoregan.themoviedbapi.model.core.Movie;
import uk.co.conoregan.themoviedbapi.model.core.MovieResultsPage;
import uk.co.conoregan.themoviedbapi.model.core.TvSeries;
import uk.co.conoregan.themoviedbapi.model.core.TvSeriesResultsPage;
import uk.co.conoregan.themoviedbapi.model.movies.MovieDb;
import uk.co.conoregan.themoviedbapi.model.tv.season.TvSeasonDb;
import uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb;
import uk.co.conoregan.themoviedbapi.tools.TmdbException;

import java.util.Collections;
import java.util.List;

@Component
public class TmdbApiClientAdapter implements TmdbClient {

    private final TmdbProperties properties;
    private volatile TmdbApi tmdbApi;

    public TmdbApiClientAdapter(TmdbProperties properties) {
        this.properties = properties;
    }

    @Override
    public boolean isConfigured() {
        return StringUtils.hasText(properties.getApiKey());
    }

    private TmdbApi client() {
        if (!isConfigured()) {
            throw new IllegalStateException("TMDB API key is not configured (catmidas.tmdb.api-key / TMDB_API_KEY)");
        }
        TmdbApi localRef = this.tmdbApi;
        if (localRef == null) {
            synchronized (this) {
                localRef = this.tmdbApi;
                if (localRef == null) {
                    localRef = new TmdbApi(properties.getApiKey());
                    this.tmdbApi = localRef;
                }
            }
        }
        return localRef;
    }

    @Override
    public List<Movie> getPopularMovies(String language, int page, String region) throws TmdbException {
        MovieResultsPage resultsPage = client().getMovieLists().getPopular(language, page, region);
        return resultsPage != null && resultsPage.getResults() != null
                ? resultsPage.getResults()
                : Collections.emptyList();
    }

    @Override
    public MovieDb getMovieDetails(int movieId, String language) throws TmdbException {
        return client().getMovies().getDetails(movieId, language);
    }

    @Override
    public List<TvSeries> getPopularSeries(String language, int page) throws TmdbException {
        TvSeriesResultsPage resultsPage = client().getTvSeriesLists().getPopular(language, page);
        return resultsPage != null && resultsPage.getResults() != null
                ? resultsPage.getResults()
                : Collections.emptyList();
    }

    @Override
    public TvSeriesDb getSeriesDetails(int seriesId, String language) throws TmdbException {
        return client().getTvSeries().getDetails(seriesId, language);
    }

    @Override
    public TvSeasonDb getSeasonDetails(int seriesId, int seasonNumber, String language) throws TmdbException {
        return client().getTvSeasons().getDetails(seriesId, seasonNumber, language);
    }
}
