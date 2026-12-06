package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupGoogleCloudArtifactRegistryPayloadBuilder {

    private String artifactRegistryProjectId;
    private String artifactRegistryRepositories;
    private String artifactRegistryLocation;
    private Boolean useInheritedSettings;

    private GitLabGroupGoogleCloudArtifactRegistryPayloadBuilder() {}

    public static GitLabGroupGoogleCloudArtifactRegistryPayloadBuilder builder() {
        return new GitLabGroupGoogleCloudArtifactRegistryPayloadBuilder();
    }

    public static GitLabGroupGoogleCloudArtifactRegistryPayloadBuilder builder(final GitLabGroupGoogleCloudArtifactRegistryPayload from) {
        return new GitLabGroupGoogleCloudArtifactRegistryPayloadBuilder()
                .artifactRegistryProjectId(from.artifactRegistryProjectId())
                .artifactRegistryRepositories(from.artifactRegistryRepositories())
                .artifactRegistryLocation(from.artifactRegistryLocation())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabGroupGoogleCloudArtifactRegistryPayloadBuilder artifactRegistryProjectId(final String artifactRegistryProjectId) {
        this.artifactRegistryProjectId = artifactRegistryProjectId;
        return this;
    }

    public GitLabGroupGoogleCloudArtifactRegistryPayloadBuilder artifactRegistryRepositories(final String artifactRegistryRepositories) {
        this.artifactRegistryRepositories = artifactRegistryRepositories;
        return this;
    }

    public GitLabGroupGoogleCloudArtifactRegistryPayloadBuilder artifactRegistryLocation(final String artifactRegistryLocation) {
        this.artifactRegistryLocation = artifactRegistryLocation;
        return this;
    }

    public GitLabGroupGoogleCloudArtifactRegistryPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupGoogleCloudArtifactRegistryPayload build() {
        return new GitLabGroupGoogleCloudArtifactRegistryPayload(artifactRegistryProjectId, artifactRegistryRepositories, artifactRegistryLocation, useInheritedSettings);
    }
}
