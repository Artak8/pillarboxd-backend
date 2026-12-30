package com.artak.pillarboxd.client.tmdb;

import org.springframework.stereotype.Service;

import com.artak.pillarboxd.enums.TMDBImageType;

import java.util.List;

@Service
public class TMDBImageService {

    private final TMDBConfigurationService configurationService;

    public TMDBImageService(TMDBConfigurationService configurationService) {
        this.configurationService = configurationService;
    }

    public String getImage(String imagePath, String size, TMDBImageType type) {

        List<String> validSizes = switch (type) {
            case BACKDROP -> configurationService.getBackdropSizes();
            case LOGO -> configurationService.getLogoSizes();
            case POSTER -> configurationService.getPosterSizes();
            case STILL -> configurationService.getStillSizes();
        };

        if (!validSizes.contains(size)) {
            throw new IllegalArgumentException(
                    "Invalid size '" + size + "' for image type " + type
            );
        }

        return configurationService.getImageBaseUrl()
                + size
                + imagePath;
    }
}