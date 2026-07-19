package com.meghraj.arop.releaseservice.dto.request;

public record DeployRequest(
        String applicationName,
        String version,
        String environment
) {
}
