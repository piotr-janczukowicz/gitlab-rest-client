package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSettingsUpdateCi(
        @Nullable Integer ciLintLimitPerUser,
        @Nullable Integer ciMaxIncludes,
        @Nullable Integer ciMaxCachesPerJob,
        @Nullable Integer ciMaxRunnerManagersPerRunner,
        @Nullable Integer ciRunnerManagerCapDeletionsPerRun,
        @Nullable Integer ciRunnerManagerCapCleanupBacklogLimit,
        @Nullable Integer ciRunnerManagerCreationCeiling,
        @Nullable Integer ciStaleRunnerManagersCleanupDeletionsPerRun,
        @Nullable Integer ciStaleRunnerManagersCleanupBacklogLimit,
        @Nullable Boolean ciLintApiRequireAuthentication,
        @Nullable Boolean ciJobLiveTraceEnabled,
        @Nullable Integer ciJobTraceUpdateInterval,
        @Nullable Integer ciJobTraceUpdateIntervalWhenBeingWatched,
        @Nullable String ciDeletePipelinesInSecondsLimitHumanReadable,
        @Nullable String ciMaxTotalYamlSizeBytes,
        @Deprecated @Nullable String ciPartitionsInSecondsLimit,
        @Nullable String ciPartitionsInSecondsLimitHumanReadable,
        @Nullable Integer ciMinutesUsageProjectsPerMinuteLimit,
        @Nullable Integer ciMinutesUsageProjectsPerHourLimit,
        @Nullable String ciTelemetryOtelEndpoint,
        @Nullable Double ciJobTelemetrySamplingRate,
        @Nullable String ciCdCatalogProjectsAllowlist,
        @Nullable String ciCdCatalogProjectsAllowlistRaw,
        @Nullable Integer ciMaxJobCandidatesPerPipeline) {}
