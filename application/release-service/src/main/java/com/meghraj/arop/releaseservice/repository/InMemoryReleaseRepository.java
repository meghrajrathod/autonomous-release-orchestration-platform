package com.meghraj.arop.releaseservice.repository;

import com.meghraj.arop.releaseservice.entity.Release;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class InMemoryReleaseRepository implements ReleaseRepository {

    private final List<Release> releases = new ArrayList<>();

    @Override
    public Release save(Release release) {
        releases.add(release);
        return release;
    }

    @Override
    public Optional<Release> findByDeploymentId(String deploymentId) {
        return releases.stream()
                .filter(release -> release.getDeploymentId().equals(deploymentId))
                .findFirst();
    }

    @Override
    public List<Release> findAll() {
        return new ArrayList<>(releases);
    }
    @Override
    public boolean deleteByDeploymentId(String deploymentId) {

    return releases.removeIf(
            release -> release.getDeploymentId().equals(deploymentId)
    );
}
}
