package com.meghraj.arop.releaseservice.service;

import com.meghraj.arop.releaseservice.dto.request.DeployRequest;
import com.meghraj.arop.releaseservice.dto.response.DeployResponse;
import com.meghraj.arop.releaseservice.entity.Release;

import java.util.List;
import java.util.Optional;

public interface ReleaseService {

    DeployResponse deploy(DeployRequest request);

    List<Release> getAllDeployments();

    Optional<Release> getDeploymentById(String deploymentId);

    boolean deleteDeploymentById(String deploymentId);
}
