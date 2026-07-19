package com.meghraj.arop.releaseservice.service;

import com.meghraj.arop.releaseservice.dto.response.HealthResponse;
import org.springframework.stereotype.Service;

@Service
public class HealthService {

    public HealthResponse getHealth() {
        return new HealthResponse(
                "UP",
                "release-service",
                "1.0.0"
        );
    }
}
