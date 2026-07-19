package com.meghraj.arop.releaseservice.dto.response;

public record DeployResponse(
        String deploymentId,
        String applicationName,
        String version,
        String environment,
        String status,
        String message
) {
}

