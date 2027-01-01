package com.artak.pillarboxd.client.tmdb;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

// Configures the REST client used to communicate with the TMDB API
@Configuration
public class TMDBAPIClient {

    @Bean
    RestClient tmdbAPIClient(RestClient.Builder builder, @Value("${TMDB_BEARER_TOKEN}") String bearerToken) {
        return builder
            // Set the base URL for all TMDB API requests
            .baseUrl("https://api.themoviedb.org/3")
            // Add the bearer token to authenticate API requests
            .defaultHeader(
                    "Authorization",
                    "Bearer " + bearerToken
            )
            .build();
    }
}