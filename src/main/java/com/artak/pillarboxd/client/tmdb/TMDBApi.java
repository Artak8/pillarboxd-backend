package com.artak.pillarboxd.client.tmdb;

import org.springframework.stereotype.Service;

@Service
public class TMDBApi {

    public final TMDBMovieService movieService;

    public TMDBApi(TMDBMovieService movieService) {
        this.movieService = movieService;

        long id = movieService.getPopularMovies().results().getFirst().id();
        String title = movieService.getMovie(id).getTitle();

        System.out.println(title);
    }
}