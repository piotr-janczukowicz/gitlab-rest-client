package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectServiceGoogleCloudArtifactRegistryPayloadBuilder {

    private String artifactRegistryProjectId;
    private String artifactRegistryRepositories;
    private String artifactRegistryLocation;
    private Boolean useInheritedSettings;

    private GitLabProjectServiceGoogleCloudArtifactRegistryPayloadBuilder() {}

    public static GitLabProjectServiceGoogleCloudArtifactRegistryPayloadBuilder builder() {
        return new GitLabProjectServiceGoogleCloudArtifactRegistryPayloadBuilder();
    }

    public static GitLabProjectServiceGoogleCloudArtifactRegistryPayloadBuilder builder(final GitLabProjectServiceGoogleCloudArtifactRegistryPayload from) {
        return new GitLabProjectServiceGoogleCloudArtifactRegistryPayloadBuilder()
                .artifactRegistryProjectId(from.artifactRegistryProjectId())
                .artifactRegistryRepositories(from.artifactRegistryRepositories())
                .artifactRegistryLocation(from.artifactRegistryLocation())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectServiceGoogleCloudArtifactRegistryPayloadBuilder artifactRegistryProjectId(final String artifactRegistryProjectId) {
        this.artifactRegistryProjectId = artifactRegistryProjectId;
        return this;
    }

    public GitLabProjectServiceGoogleCloudArtifactRegistryPayloadBuilder artifactRegistryRepositories(final String artifactRegistryRepositories) {
        this.artifactRegistryRepositories = artifactRegistryRepositories;
        return this;
    }

    public GitLabProjectServiceGoogleCloudArtifactRegistryPayloadBuilder artifactRegistryLocation(final String artifactRegistryLocation) {
        this.artifactRegistryLocation = artifactRegistryLocation;
        return this;
    }

    public GitLabProjectServiceGoogleCloudArtifactRegistryPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectServiceGoogleCloudArtifactRegistryPayload build() {
        return new GitLabProjectServiceGoogleCloudArtifactRegistryPayload(artifactRegistryProjectId, artifactRegistryRepositories, artifactRegistryLocation, useInheritedSettings);
    }
}
