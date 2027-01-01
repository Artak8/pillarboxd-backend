package com.artak.pillarboxd.dto.tmdb;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

// Represents the results returned when getting reviews for a movie
public record TMDBMovieReviews(
    List<TMDBMovieReview> results,

    @JsonProperty("total_pages")
    long totalPages
) {}