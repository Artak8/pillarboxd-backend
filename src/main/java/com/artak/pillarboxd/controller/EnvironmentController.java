package com.artak.pillarboxd.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EnvironmentController {
    // Retrieves the application name, version, and allowed origins
    @Value("${spring.application.name}")
    private String appName;

    @Value("${spring.application.version}")
    private String appVersion;

    @Value("${cors.allowed-origins}")
    private String corsOrigins;

    /*
        Creates two test pages
        1. Return the environment the app is operating in
        2. Return an "alive"
    */
    @GetMapping("/env")
    public String env() {
        return "App: " + appName + " " + appVersion + ", CORS: " + corsOrigins;
    }

    @GetMapping("/")
    public ResponseEntity<String> root() {
        return ResponseEntity.ok("alive");
    }
}
