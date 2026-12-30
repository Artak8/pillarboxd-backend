package com.artak.pillarboxd.tmdb.dto;

import java.util.List;

public record MovieSearch(
    int page,
    List<Movie> results
) {}