package com.artak.pillarboxd.dto.tmdb;

// Represents the combined movie information retrieved from the TMDB API
public record TMDBMovie(
    TMDBMovieDetails movieDetails,
    TMDBMovieReviews movieReviews
) {}