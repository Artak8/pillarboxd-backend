package com.artak.pillarboxd.tmdb;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.artak.pillarboxd.tmdb.dto.Movie;
import com.artak.pillarboxd.tmdb.dto.MovieSearch;
import com.artak.pillarboxd.tmdb.model.TMDBMovie;

@Service
public class TMDBMovieService {

    private final RestClient tmdbApiClient;
    private final TMDBImageService imageService;

    public TMDBMovieService(RestClient tmdbApiClient, TMDBImageService imageService) {
        this.tmdbApiClient = tmdbApiClient;
        this.imageService = imageService;
    }

    public MovieSearch getPopularMovies() {
        return tmdbApiClient.get()
            .uri(uriBuilder -> uriBuilder
                    .path("/movie/popular")
                    .queryParam("page", 1)
                    .queryParam("include_adult", true)
                    .build())
            .retrieve()
            .body(MovieSearch.class);
    }
    
    public MovieSearch searchMovies(String movieName, int pageNumber, boolean includeAdult) {
        return tmdbApiClient.get()
            .uri(uriBuilder -> uriBuilder
                    .path("/search/movie")
                    .queryParam("query", movieName)
                    .queryParam("page", pageNumber)
                    .queryParam("include_adult", includeAdult)
                    .build())
            .retrieve()
            .body(MovieSearch.class);
    }

    public TMDBMovie getMovie(long movieID) {
        Movie movie = tmdbApiClient.get()
            .uri("/movie/" + movieID)
            .retrieve()
            .body(Movie.class);

        return new TMDBMovie(imageService, movie);
    }
}