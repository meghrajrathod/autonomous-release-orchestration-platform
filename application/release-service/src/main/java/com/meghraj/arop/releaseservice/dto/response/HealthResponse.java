package com.meghraj.arop.releaseservice.dto.response;

public record HealthResponse(
        String status,
        String application,
        String version
) {
}
