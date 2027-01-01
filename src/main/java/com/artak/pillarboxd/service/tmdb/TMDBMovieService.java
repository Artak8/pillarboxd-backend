package com.artak.pillarboxd.service.tmdb;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.artak.pillarboxd.dto.tmdb.TMDBMovieDetails;
import com.artak.pillarboxd.dto.tmdb.TMDBMovieReview;
import com.artak.pillarboxd.dto.tmdb.TMDBMovieReviews;
import com.artak.pillarboxd.dto.tmdb.TMDBMovieSearch;
import com.artak.pillarboxd.dto.tmdb.TMDBMovie;
import com.artak.pillarboxd.enums.tmdb.TMDBImageType;

@Service
public class TMDBMovieService {

    private final RestClient tmdbApiClient;
    private final TMDBImageService imageService;

    public TMDBMovieService(RestClient tmdbApiClient, TMDBImageService imageService) {
        this.tmdbApiClient = tmdbApiClient;
        this.imageService = imageService;
    }

    // Retrieves a list of trending movies
    public TMDBMovieSearch getTrendingMovies() {
        TMDBMovieSearch movieSearch = tmdbApiClient.get()
            .uri("/trending/movie/day")
            .retrieve()
            .body(TMDBMovieSearch.class);
        
        return resolveMovieImages(movieSearch);
    }

    // Searches for movies by name and returns a list of results
    public TMDBMovieSearch searchMovies(String movieName, int pageNumber) {
        TMDBMovieSearch movieSearch = tmdbApiClient.get()
            .uri(uriBuilder -> uriBuilder
                    .path("/search/movie")
                    .queryParam("query", movieName)
                    .queryParam("page", pageNumber)
                    .queryParam("include_adult", true)
                    .build())
            .retrieve()
            .body(TMDBMovieSearch.class);

        return resolveMovieImages(movieSearch);
    }

    // Retrieves a movie by ID
    public TMDBMovie getMovie(long movieID) {
        TMDBMovieDetails movieDetails = tmdbApiClient.get()
            .uri("/movie/" + movieID)
            .retrieve()
            .body(TMDBMovieDetails.class);

        TMDBMovieReviews movieReviews = tmdbApiClient.get()
            .uri("/movie/" + movieID + "/reviews")
            .retrieve()
            .body(TMDBMovieReviews.class);

        return new TMDBMovie(resolveMovieImages(movieDetails), resolveReviewProfileImages(movieReviews));
    }

    // Resolves the backdrop and poster image URLs for a movie
    private TMDBMovieDetails resolveMovieImages(TMDBMovieDetails movieDetails) {
        return new TMDBMovieDetails(
            imageService.getImage(
                movieDetails.backdropPath(),
                TMDBImageType.BACKDROP
            ),
            movieDetails.id(),
            movieDetails.imdbID(),
            movieDetails.overview(),
            imageService.getImage(
                movieDetails.posterPath(),
                TMDBImageType.POSTER
            ),
            movieDetails.releaseDate(),
            movieDetails.tagline(),
            movieDetails.title(),
            movieDetails.rating()
        );
    }

    // Resolves movie images for each movie in the search results
    private TMDBMovieSearch resolveMovieImages(TMDBMovieSearch movieSearch) {
        return new TMDBMovieSearch(
            movieSearch.results().stream()
                .map(this::resolveMovieImages)
                .toList(),
            movieSearch.totalPages()
        );
    }

    // Resolves profile avatar URLs for each review
    private TMDBMovieReviews resolveReviewProfileImages(TMDBMovieReviews movieReviews) {
        return new TMDBMovieReviews(
            movieReviews.results().stream()
                .map(review -> new TMDBMovieReview(
                    review.author(),
                    new TMDBMovieReview.AuthorDetails(
                        imageService.getProfileAvatar(
                            review.authorDetails().avatarPath()
                        ),
                        review.authorDetails().rating()
                    ),
                    review.content(),
                    review.createdAt()
                ))
                .toList(),
            movieReviews.totalPages()
        );
    }
}