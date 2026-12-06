package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabApplicationSettingZoekt(
        @Nullable String zoektIndexingEnabled,
        @Nullable String zoektSearchEnabled,
        @Nullable String zoektIndexingPaused,
        @Nullable String zoektAutoIndexRootNamespace,
        @Nullable String zoektCacheResponse,
        @Nullable String zoektCpuToTasksRatio,
        @Nullable String zoektForceReindexingPercentage,
        @Nullable String zoektIndexingParallelism,
        @Nullable String zoektRolloutBatchSize,
        @Nullable String zoektLostNodeThreshold,
        @Nullable String zoektIndexingTimeout,
        @Nullable String zoektMaximumFiles,
        @Nullable String zoektIndexedFileSizeLimit,
        @Nullable String zoektTrigramMax,
        @Nullable String zoektRolloutRetryInterval,
        @Nullable String zoektDefaultNumberOfReplicas,
        @Nullable String zoektMaxProjectsForLegacySearch,
        @JsonProperty("zoekt_max_restarts_15m") @Nullable String zoektMaxRestarts15m,
        @Nullable String zoektInitialIndexingLimit) {}
