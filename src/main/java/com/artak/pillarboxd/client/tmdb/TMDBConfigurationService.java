package com.artak.pillarboxd.client.tmdb;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.artak.pillarboxd.dto.Configuration;

import java.util.List;

import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

@Service
public class TMDBConfigurationService {

    private final RestClient tmdbApiClient;

    private Configuration configuration;

    public TMDBConfigurationService(RestClient tmdbApiClient) {
        this.tmdbApiClient = tmdbApiClient;
    }

    public Configuration getConfiguration() {
        return tmdbApiClient.get()
                .uri("/configuration")
                .retrieve()
                .body(Configuration.class);
    }

    @EventListener(ApplicationReadyEvent.class)
    public void loadConfiguration() {
        this.configuration = getConfiguration();
    }

    public String getImageBaseUrl() {
        return configuration.images().secureBaseURL();
    }

    public List<String> getBackdropSizes() {
        return configuration.images().backdropSizes();
    }

    public List<String> getLogoSizes() {
        return configuration.images().logoSizes();
    }

    public List<String> getPosterSizes() {
        return configuration.images().posterSizes();
    }

    public List<String> getStillSizes() {
        return configuration.images().stillSizes();
    }
}