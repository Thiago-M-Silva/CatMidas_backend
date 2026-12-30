package com.example.catalogo.shared.tmdb;

import uk.co.conoregan.themoviedbapi.model.core.Movie;
import uk.co.conoregan.themoviedbapi.model.core.TvSeries;
import uk.co.conoregan.themoviedbapi.model.movies.MovieDb;
import uk.co.conoregan.themoviedbapi.model.tv.season.TvSeasonDb;
import uk.co.conoregan.themoviedbapi.model.tv.series.TvSeriesDb;
import uk.co.conoregan.themoviedbapi.tools.TmdbException;

import java.util.List;

public interface TmdbClient {

    boolean isConfigured();

    List<Movie> getPopularMovies(String language, int page, String region) throws TmdbException;

    MovieDb getMovieDetails(int movieId, String language) throws TmdbException;

    List<TvSeries> getPopularSeries(String language, int page) throws TmdbException;

    TvSeriesDb getSeriesDetails(int seriesId, String language) throws TmdbException;

    TvSeasonDb getSeasonDetails(int seriesId, int seasonNumber, String language) throws TmdbException;
}
