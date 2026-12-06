package io.github.piotr_janczukowicz.gitlab.api.projectclusters;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectClustersUpdatePayload(
        @Nullable String name,
        @Nullable String domain,
        @Nullable String environmentScope,
        @Nullable Boolean namespacePerEnvironment,
        @Nullable Long managementProjectId,
        @Nullable Boolean enabled,
        @Nullable Boolean managed,
        @Nullable GitLabProjectClustersUpdatePlatformKubernetesAttributes platformKubernetesAttributes) {}
