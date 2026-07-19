package com.meghraj.arop.releaseservice.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import com.meghraj.arop.releaseservice.dto.response.HealthResponse;
import com.meghraj.arop.releaseservice.service.HealthService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class HealthController {

    private final HealthService healthService;

    public HealthController(HealthService healthService) {
        this.healthService = healthService;
    }

    @GetMapping("/health")
    public HealthResponse health() {
        return healthService.getHealth();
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
