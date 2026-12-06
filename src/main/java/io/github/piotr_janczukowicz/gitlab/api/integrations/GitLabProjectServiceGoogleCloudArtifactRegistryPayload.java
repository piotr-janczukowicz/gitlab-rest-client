package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectServiceGoogleCloudArtifactRegistryPayload(
        String artifactRegistryProjectId,
        String artifactRegistryRepositories,
        String artifactRegistryLocation,
        @Nullable Boolean useInheritedSettings) {
    public GitLabProjectServiceGoogleCloudArtifactRegistryPayload {
        requireNonNull(artifactRegistryProjectId, "artifactRegistryProjectId");
        requireNonNull(artifactRegistryRepositories, "artifactRegistryRepositories");
        requireNonNull(artifactRegistryLocation, "artifactRegistryLocation");
    }
}
