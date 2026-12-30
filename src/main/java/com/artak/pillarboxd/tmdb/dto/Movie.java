package com.artak.pillarboxd.tmdb.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record Movie(
    @JsonProperty("backdrop_path")
    String backdropPath,

    long id,

    @JsonProperty("imdb_id")
    String imdbID,

    @JsonProperty("poster_path")
    String posterPath,

    @JsonProperty("original_title")
    String originalTitle
) {}