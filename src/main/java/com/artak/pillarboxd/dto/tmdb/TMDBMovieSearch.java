package com.artak.pillarboxd.dto.tmdb;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

// Represents the results returned when searching for movies
public record TMDBMovieSearch(
    List<TMDBMovieDetails> results,

    @JsonProperty("total_pages")
    long totalPages
) {}