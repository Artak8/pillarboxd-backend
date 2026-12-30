package com.artak.pillarboxd.dto;

import java.util.List;

public record MovieSearch(
    int page,
    List<Movie> results
) {}