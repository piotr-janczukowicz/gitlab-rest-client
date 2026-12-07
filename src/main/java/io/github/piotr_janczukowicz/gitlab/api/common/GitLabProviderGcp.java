package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProviderGcp(
        @Nullable Long clusterId,
        @Nullable String statusName,
        @Nullable String gcpProjectId,
        @Nullable String zone,
        @Nullable String machineType,
        @Nullable Integer numNodes,
        @Nullable String endpoint) {}
