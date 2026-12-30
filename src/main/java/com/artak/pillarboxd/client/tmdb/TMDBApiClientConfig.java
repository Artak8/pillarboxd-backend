package com.artak.pillarboxd.client.tmdb;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class TMDBApiClientConfig {

    @Bean
    RestClient tmdbApiClient(RestClient.Builder builder, @Value("${TMDB_BEARER_TOKEN}") String bearerToken) {
        return builder
                .baseUrl("https://api.themoviedb.org/3")
                .defaultHeader(
                        "Authorization",
                        "Bearer " + bearerToken
                )
                .build();
    }
}