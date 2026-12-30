package com.artak.pillarboxd.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EnvironmentController {
    // Retrieve the application name, version, and allowed origins
    @Value("${spring.application.name}")
    private String appName;

    @Value("${spring.application.version}")
    private String appVersion;

    @Value("${cors.allowed-origins}")
    private String corsOrigins;

    /*
        Create two test pages
        1. For checking the environment the app is running in
        2. Get a heartbeat from the backend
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
