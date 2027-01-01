package com.artak.pillarboxd.service.tmdb;

import org.springframework.stereotype.Service;

import com.artak.pillarboxd.enums.tmdb.TMDBImageType;

@Service
public class TMDBImageService {

    private static final String BACKDROP_SIZE = "w1280";
    private static final String POSTER_SIZE = "w780";
    private static final String PROFILE_SIZE = "w185";

    private final TMDBConfigurationService configurationService;

    public TMDBImageService(TMDBConfigurationService configurationService) {
        this.configurationService = configurationService;
    }

    // Returns an image URL after validating the requested size
    public String getImage(String imagePath, TMDBImageType type) {

        if (imagePath == null) {
            return null;
        }

        String size = switch (type) {
            case BACKDROP -> BACKDROP_SIZE;
            case POSTER -> POSTER_SIZE;
            case PROFILE -> PROFILE_SIZE;
        };


        return configurationService.getImageBaseUrl()
                + size
                + imagePath;
    }

    // Resolves a TMDB or Gravatar avatar URL
    public String getProfileAvatar(String avatarPath) {

        if (avatarPath == null) {
            return null;
        }

        // Gravatar URLs are already complete
        if (avatarPath.startsWith("/https://") ||
            avatarPath.startsWith("/http://")) {
            return avatarPath.substring(1);
        }

        // Otherwise, this is a regular TMDB image
        return getImage(avatarPath, TMDBImageType.PROFILE);
    }
}