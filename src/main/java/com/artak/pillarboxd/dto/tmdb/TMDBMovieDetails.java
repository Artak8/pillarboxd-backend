package com.artak.pillarboxd.dto.tmdb;

import com.fasterxml.jackson.annotation.JsonProperty;

// Represents movie information returned by the TMDB API
public record TMDBMovieDetails(
    @JsonProperty("backdrop_path")
    String backdropPath,

    long id,

    @JsonProperty("imdb_id")
    String imdbID,

    String overview,

    @JsonProperty("poster_path")
    String posterPath,

    @JsonProperty("release_date")
    String releaseDate,

    String tagline,

    String title,

    @JsonProperty("vote_average")
    String rating
) {}