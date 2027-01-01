package com.artak.pillarboxd.service.tmdb;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.artak.pillarboxd.dto.tmdb.TMDBConfiguration;

import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

// Retrieves and manages the TMDB API configuration
@Service
public class TMDBConfigurationService {

    private final RestClient tmdbAPIClient;
    private TMDBConfiguration configuration;

    public TMDBConfigurationService(RestClient tmdbAPIClient) {
        this.tmdbAPIClient = tmdbAPIClient;
    }

    // Fetches the configuration from TMDB
    public TMDBConfiguration getConfiguration() {
        return tmdbAPIClient.get()
                .uri("/configuration")
                .retrieve()
                .body(TMDBConfiguration.class);
    }

    // Loads and stores the configuration once the application is ready
    @EventListener(ApplicationReadyEvent.class)
    public void loadConfiguration() {
        this.configuration = getConfiguration();
    }

    // Returns the base URL used to construct TMDB image URLs
    public String getImageBaseUrl() {
        return configuration.images().secureBaseURL();
    }
}