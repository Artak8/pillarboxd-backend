package com.artak.pillarboxd.tmdb;

import org.springframework.stereotype.Service;

@Service
public class TMDBApi {

    public final TMDBMovieService movieService;

    public TMDBApi(TMDBMovieService movieService) {
        this.movieService = movieService;
    }
}