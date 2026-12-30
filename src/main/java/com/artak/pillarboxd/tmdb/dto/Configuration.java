package com.artak.pillarboxd.tmdb.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public record Configuration(Images images) {
    public record Images(
        @JsonProperty("secure_base_url")
        String secureBaseURL,

        @JsonProperty("backdrop_sizes")
        List<String> backdropSizes,

        @JsonProperty("logo_sizes")
        List<String> logoSizes,

        @JsonProperty("poster_sizes")
        List<String> posterSizes,

        @JsonProperty("still_sizes")
        List<String> stillSizes
    ) {}
}