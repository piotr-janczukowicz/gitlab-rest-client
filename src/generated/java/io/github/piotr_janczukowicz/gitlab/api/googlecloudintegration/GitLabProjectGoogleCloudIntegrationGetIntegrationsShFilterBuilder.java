package io.github.piotr_janczukowicz.gitlab.api.googlecloudintegration;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectGoogleCloudIntegrationGetIntegrationsShFilterBuilder {

    private Boolean enableGoogleCloudArtifactRegistry;
    private String googleCloudArtifactRegistryProjectId;

    private GitLabProjectGoogleCloudIntegrationGetIntegrationsShFilterBuilder() {}

    public static GitLabProjectGoogleCloudIntegrationGetIntegrationsShFilterBuilder builder() {
        return new GitLabProjectGoogleCloudIntegrationGetIntegrationsShFilterBuilder();
    }

    public static GitLabProjectGoogleCloudIntegrationGetIntegrationsShFilterBuilder builder(final GitLabProjectGoogleCloudIntegrationGetIntegrationsShFilter from) {
        return new GitLabProjectGoogleCloudIntegrationGetIntegrationsShFilterBuilder()
                .enableGoogleCloudArtifactRegistry(from.enableGoogleCloudArtifactRegistry())
                .googleCloudArtifactRegistryProjectId(from.googleCloudArtifactRegistryProjectId());
    }

    public GitLabProjectGoogleCloudIntegrationGetIntegrationsShFilterBuilder enableGoogleCloudArtifactRegistry(final Boolean enableGoogleCloudArtifactRegistry) {
        this.enableGoogleCloudArtifactRegistry = enableGoogleCloudArtifactRegistry;
        return this;
    }

    public GitLabProjectGoogleCloudIntegrationGetIntegrationsShFilterBuilder googleCloudArtifactRegistryProjectId(final String googleCloudArtifactRegistryProjectId) {
        this.googleCloudArtifactRegistryProjectId = googleCloudArtifactRegistryProjectId;
        return this;
    }

    public GitLabProjectGoogleCloudIntegrationGetIntegrationsShFilter build() {
        return new GitLabProjectGoogleCloudIntegrationGetIntegrationsShFilter(enableGoogleCloudArtifactRegistry, googleCloudArtifactRegistryProjectId);
    }
}
