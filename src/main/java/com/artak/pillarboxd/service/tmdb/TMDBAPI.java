package com.artak.pillarboxd.service.tmdb;

import org.springframework.stereotype.Service;

// Provides access to the TMDB services
@Service
public class TMDBAPI {

    private final TMDBMovieService movieService;

    public TMDBAPI(TMDBMovieService movieService) {
        this.movieService = movieService;
    }

    // Returns the movie service
    public TMDBMovieService getMovieService() {
        return movieService;
    }
}