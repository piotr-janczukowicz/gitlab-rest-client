package io.github.piotr_janczukowicz.gitlab.api.instanceclusters;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceClustersUpdatePayload(
        @Nullable String name,
        @Nullable Boolean enabled,
        @Nullable String environmentScope,
        @Nullable Boolean namespacePerEnvironment,
        @Nullable String domain,
        @Nullable Long managementProjectId,
        @Nullable Boolean managed,
        @Nullable GitLabInstanceClustersUpdatePlatformKubernetesAttributes platformKubernetesAttributes) {}
