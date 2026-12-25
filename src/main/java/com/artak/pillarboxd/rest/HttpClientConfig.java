package com.artak.pillarboxd.rest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class HttpClientConfig {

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

    @Bean
    RestClient tmdbImageClient(RestClient.Builder builder) {
        return builder
                .baseUrl("https://image.tmdb.org/t/p/")
                .build();
    }
}