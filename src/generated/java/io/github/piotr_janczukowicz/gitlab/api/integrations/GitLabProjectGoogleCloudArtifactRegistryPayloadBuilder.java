package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectGoogleCloudArtifactRegistryPayloadBuilder {

    private String artifactRegistryProjectId;
    private String artifactRegistryRepositories;
    private String artifactRegistryLocation;
    private Boolean useInheritedSettings;

    private GitLabProjectGoogleCloudArtifactRegistryPayloadBuilder() {}

    public static GitLabProjectGoogleCloudArtifactRegistryPayloadBuilder builder() {
        return new GitLabProjectGoogleCloudArtifactRegistryPayloadBuilder();
    }

    public static GitLabProjectGoogleCloudArtifactRegistryPayloadBuilder builder(final GitLabProjectGoogleCloudArtifactRegistryPayload from) {
        return new GitLabProjectGoogleCloudArtifactRegistryPayloadBuilder()
                .artifactRegistryProjectId(from.artifactRegistryProjectId())
                .artifactRegistryRepositories(from.artifactRegistryRepositories())
                .artifactRegistryLocation(from.artifactRegistryLocation())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectGoogleCloudArtifactRegistryPayloadBuilder artifactRegistryProjectId(final String artifactRegistryProjectId) {
        this.artifactRegistryProjectId = artifactRegistryProjectId;
        return this;
    }

    public GitLabProjectGoogleCloudArtifactRegistryPayloadBuilder artifactRegistryRepositories(final String artifactRegistryRepositories) {
        this.artifactRegistryRepositories = artifactRegistryRepositories;
        return this;
    }

    public GitLabProjectGoogleCloudArtifactRegistryPayloadBuilder artifactRegistryLocation(final String artifactRegistryLocation) {
        this.artifactRegistryLocation = artifactRegistryLocation;
        return this;
    }

    public GitLabProjectGoogleCloudArtifactRegistryPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectGoogleCloudArtifactRegistryPayload build() {
        return new GitLabProjectGoogleCloudArtifactRegistryPayload(artifactRegistryProjectId, artifactRegistryRepositories, artifactRegistryLocation, useInheritedSettings);
    }
}
