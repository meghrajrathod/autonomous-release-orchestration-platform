package com.meghraj.arop.releaseservice.service;

import com.meghraj.arop.releaseservice.dto.request.DeployRequest;
import com.meghraj.arop.releaseservice.dto.response.DeployResponse;
import com.meghraj.arop.releaseservice.entity.Release;
import com.meghraj.arop.releaseservice.exception.ResourceNotFoundException;
import com.meghraj.arop.releaseservice.repository.ReleaseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class DeploymentService implements ReleaseService {

    private final ReleaseRepository releaseRepository;

    public DeploymentService(ReleaseRepository releaseRepository) {
        this.releaseRepository = releaseRepository;
    }

    @Override
    public DeployResponse deploy(DeployRequest request) {

        String deploymentId = UUID.randomUUID().toString();

        Release release = new Release(
                deploymentId,
                request.applicationName(),
                request.version(),
                request.environment(),
                "SUCCESS"
        );

        releaseRepository.save(release);

        return new DeployResponse(
                deploymentId,
                request.applicationName(),
                request.version(),
                request.environment(),
                "SUCCESS",
                "Deployment request accepted successfully."
        );
    }

    @Override
    public List<Release> getAllDeployments() {
        return releaseRepository.findAll();
    }

    @Override
    public Release getDeploymentById(String deploymentId) {

        return releaseRepository.findByDeploymentId(deploymentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Deployment not found: " + deploymentId));
    }

    @Override
    public boolean deleteDeploymentById(String deploymentId) {
        return releaseRepository.deleteByDeploymentId(deploymentId);
    }
}
