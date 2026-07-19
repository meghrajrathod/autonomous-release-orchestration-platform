package com.meghraj.arop.releaseservice.entity;

public class Release {

    private String deploymentId;
    private String applicationName;
    private String version;
    private String environment;
    private String status;

    public Release() {
    }

    public Release(String deploymentId,
                   String applicationName,
                   String version,
                   String environment,
                   String status) {
        this.deploymentId = deploymentId;
        this.applicationName = applicationName;
        this.version = version;
        this.environment = environment;
        this.status = status;
    }

    public String getDeploymentId() {
        return deploymentId;
    }

    public void setDeploymentId(String deploymentId) {
        this.deploymentId = deploymentId;
    }

    public String getApplicationName() {
        return applicationName;
    }

    public void setApplicationName(String applicationName) {
        this.applicationName = applicationName;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public String getEnvironment() {
        return environment;
    }

    public void setEnvironment(String environment) {
        this.environment = environment;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
