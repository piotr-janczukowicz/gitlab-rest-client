package io.github.piotr_janczukowicz.gitlab.api.projectclusters;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectClusterUserCreatePayload(
        String name,
        @Nullable Boolean enabled,
        @Nullable String domain,
        @Nullable String environmentScope,
        @Nullable Boolean namespacePerEnvironment,
        @Nullable Long managementProjectId,
        @Nullable Boolean managed,
        GitLabProjectClusterUserCreatePlatformKubernetesAttributes platformKubernetesAttributes) {
    public GitLabProjectClusterUserCreatePayload {
        requireNonNull(name, "name");
        requireNonNull(platformKubernetesAttributes, "platformKubernetesAttributes");
    }
}
