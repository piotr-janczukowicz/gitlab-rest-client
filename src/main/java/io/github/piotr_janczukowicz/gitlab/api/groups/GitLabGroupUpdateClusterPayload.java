package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupUpdateClusterPayload(
        @Nullable String name,
        @Nullable Boolean enabled,
        @Nullable String domain,
        @Nullable String environmentScope,
        @Nullable Boolean namespacePerEnvironment,
        @Nullable Long managementProjectId,
        @Nullable Boolean managed,
        @Nullable GitLabGroupUpdateClusterPlatformKubernetesAttributes platformKubernetesAttributes) {}
