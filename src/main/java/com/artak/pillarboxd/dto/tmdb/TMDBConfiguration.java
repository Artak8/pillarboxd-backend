package com.artak.pillarboxd.dto.tmdb;

import com.fasterxml.jackson.annotation.JsonProperty;

// Represents the configuration returned by the TMDB API
public record TMDBConfiguration(Images images) {
    // Contains the base URL and available image sizes
    public record Images(
        @JsonProperty("secure_base_url")
        String secureBaseURL
    ) {}
}