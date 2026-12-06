package io.github.piotr_janczukowicz.gitlab.api.groups;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupClusterUserCreatePayload(
        String name,
        @Nullable Boolean enabled,
        @Nullable String environmentScope,
        @Nullable Boolean namespacePerEnvironment,
        @Nullable String domain,
        @Nullable Long managementProjectId,
        @Nullable Boolean managed,
        GitLabGroupClusterUserCreatePlatformKubernetesAttributes platformKubernetesAttributes) {
    public GitLabGroupClusterUserCreatePayload {
        requireNonNull(name, "name");
        requireNonNull(platformKubernetesAttributes, "platformKubernetesAttributes");
    }
}
