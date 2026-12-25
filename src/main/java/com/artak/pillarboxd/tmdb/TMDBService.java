package com.artak.pillarboxd.tmdb;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class TMDBService implements CommandLineRunner {

    private final TMDBApi tmdbApi;

    public TMDBService(TMDBApi tmdbApi) {
        this.tmdbApi = tmdbApi;
    }

    @Override
    public void run(String... args) {
        System.out.println(tmdbApi.getConfiguration());
    }
}