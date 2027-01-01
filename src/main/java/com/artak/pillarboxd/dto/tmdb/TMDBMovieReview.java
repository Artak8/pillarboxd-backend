package com.artak.pillarboxd.dto.tmdb;

import com.fasterxml.jackson.annotation.JsonProperty;

// Represents a review for a movie
public record TMDBMovieReview(
    String author,

    @JsonProperty("author_details")
    AuthorDetails authorDetails,

    String content,
    
    @JsonProperty("created_at")
    String createdAt
) {
    public record AuthorDetails(
        @JsonProperty("avatar_path")
        String avatarPath,

        Double rating
    ) {}
}