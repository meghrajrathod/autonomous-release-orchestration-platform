package com.meghraj.arop.releaseservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HealthController {

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of(
                "status", "UP",
                "application", "release-service",
                "version", "1.0.0"
        );
    }

    @GetMapping("/version")
    public Map<String, String> version() {
        return Map.of(
                "application", "release-service",
                "version", "1.0.0",
                "environment", "development"
        );
    }
}
