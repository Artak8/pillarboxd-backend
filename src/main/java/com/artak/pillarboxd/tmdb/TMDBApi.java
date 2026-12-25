package com.artak.pillarboxd.tmdb;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class TMDBApi {

    private final RestClient tmdbApiClient;

    public TMDBApi(@Qualifier("tmdbApiClient") RestClient tmdbApiClient) {
        this.tmdbApiClient = tmdbApiClient;
    }

    public String getConfiguration() {
        return tmdbApiClient.get()
                .uri("/configuration")
                .retrieve()
                .body(String.class);
    }
}