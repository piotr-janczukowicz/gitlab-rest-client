package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupGoogleCloudArtifactRegistryPayload(
        String artifactRegistryProjectId,
        String artifactRegistryRepositories,
        String artifactRegistryLocation,
        @Nullable Boolean useInheritedSettings) {
    public GitLabGroupGoogleCloudArtifactRegistryPayload {
        requireNonNull(artifactRegistryProjectId, "artifactRegistryProjectId");
        requireNonNull(artifactRegistryRepositories, "artifactRegistryRepositories");
        requireNonNull(artifactRegistryLocation, "artifactRegistryLocation");
    }
}
