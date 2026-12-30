package com.artak.pillarboxd.model;

import com.artak.pillarboxd.client.tmdb.TMDBImageService;
import com.artak.pillarboxd.dto.Movie;
import com.artak.pillarboxd.enums.TMDBImageType;

public class TMDBMovie {

    private final TMDBImageService imageService;
    private final Movie movieDetails;

    public TMDBMovie(TMDBImageService imageService, Movie movieDetails) {
        this.imageService = imageService;
        this.movieDetails = movieDetails;
    }

    public String getTitle() {
        return movieDetails.originalTitle();
    }

    public String getBackdrop(String size) {
        return imageService.getImage(movieDetails.backdropPath(), size, TMDBImageType.BACKDROP);
    }

    public String getPoster(String size) {
        return imageService.getImage(movieDetails.posterPath(), size, TMDBImageType.POSTER);
    }
}