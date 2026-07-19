package com.meghraj.arop.releaseservice.repository;

import com.meghraj.arop.releaseservice.entity.Release;

import java.util.List;
import java.util.Optional;

public interface ReleaseRepository {

    Release save(Release release);

    Optional<Release> findByDeploymentId(String deploymentId);

    List<Release> findAll();
    
    boolean deleteByDeploymentId(String deploymentId);
}

