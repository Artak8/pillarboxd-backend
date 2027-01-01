package com.artak.pillarboxd.controller.tmdb;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.artak.pillarboxd.dto.tmdb.TMDBMovieSearch;
import com.artak.pillarboxd.dto.tmdb.TMDBMovie;
import com.artak.pillarboxd.service.tmdb.TMDBAPI;

// Handles HTTP requests related to movies
@RestController
@RequestMapping("/api/movies")
public class MovieController {

    private final TMDBAPI tmdbAPI;

    public MovieController(TMDBAPI tmdbAPI) {
        this.tmdbAPI = tmdbAPI;
    }

    // Returns a list of popular movies
    @GetMapping("/trending")
    public ResponseEntity<TMDBMovieSearch> getTrendingMovies() {
        return ResponseEntity.ok(
            tmdbAPI.getMovieService().getTrendingMovies()
        );
    }

    // Searches for movies using a query and optional page number
    @GetMapping("/search")
    public ResponseEntity<TMDBMovieSearch> searchMovies(
            @RequestParam String query,
            @RequestParam(defaultValue = "1") int pageNumber
        ) {

        return ResponseEntity.ok(
            tmdbAPI.getMovieService().searchMovies(query, pageNumber)
        );
    }

    // Returns the details of a movie by its ID
    @GetMapping("/{id}")
    public ResponseEntity<TMDBMovie> getMovie(
            @PathVariable Long id) {

        return ResponseEntity.ok(
            tmdbAPI.getMovieService().getMovie(id)
        );
    }
}