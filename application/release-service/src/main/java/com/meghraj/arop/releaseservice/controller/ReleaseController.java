package com.meghraj.arop.releaseservice.controller;

import com.meghraj.arop.releaseservice.dto.request.DeployRequest;
import com.meghraj.arop.releaseservice.dto.response.DeployResponse;
import com.meghraj.arop.releaseservice.entity.Release;
import com.meghraj.arop.releaseservice.service.ReleaseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1")
public class ReleaseController {

    private final ReleaseService releaseService;

    public ReleaseController(ReleaseService releaseService) {
        this.releaseService = releaseService;
    }

    @PostMapping("/deploy")
    public DeployResponse deploy(@RequestBody DeployRequest request) {
        return releaseService.deploy(request);
    }

    @GetMapping("/deployments")
    public List<Release> getAllDeployments() {
        return releaseService.getAllDeployments();
    }

    @GetMapping("/deployments/{deploymentId}")
    public Optional<Release> getDeploymentById(
            @PathVariable String deploymentId) {

        return releaseService.getDeploymentById(deploymentId);
    }

    @DeleteMapping("/deployments/{deploymentId}")
    public boolean deleteDeploymentById(
            @PathVariable String deploymentId) {

        return releaseService.deleteDeploymentById(deploymentId);
    }
}
