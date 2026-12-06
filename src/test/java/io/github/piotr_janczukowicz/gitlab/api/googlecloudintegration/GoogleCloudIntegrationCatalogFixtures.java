package io.github.piotr_janczukowicz.gitlab.api.googlecloudintegration;

public final class GoogleCloudIntegrationCatalogFixtures {

    private GoogleCloudIntegrationCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabProjectGoogleCloudIntegrationGetIntegrationsShFilter
            projectGoogleCloudIntegrationGetIntegrationsShFilter() {
        return GitLabProjectGoogleCloudIntegrationGetIntegrationsShFilterBuilder.builder()
                .enableGoogleCloudArtifactRegistry(true)
                .googleCloudArtifactRegistryProjectId("my-project-123")
                .build();
    }

    public static GitLabProjectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilter
            projectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilter() {
        return GitLabProjectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilterBuilder.builder()
                .googleCloudProjectId("my-project-123")
                .build();
    }
}
