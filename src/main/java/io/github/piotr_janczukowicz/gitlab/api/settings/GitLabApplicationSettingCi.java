package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabApplicationSettingCi(
        @Nullable String ciDeletePipelinesInSecondsLimitHumanReadable,
        @Nullable String ciJobLiveTraceEnabled,
        @Nullable Integer ciJobTraceUpdateInterval,
        @Nullable Integer ciJobTraceUpdateIntervalWhenBeingWatched,
        @Nullable String ciLintApiRequireAuthentication,
        @Nullable String ciPartitionsInSecondsLimitHumanReadable,
        @Nullable String ciLintLimitPerUser,
        @Nullable String ciMaxIncludes,
        @Nullable String ciMaxCachesPerJob,
        @Nullable String ciMaxRunnerManagersPerRunner,
        @Nullable String ciRunnerManagerCapDeletionsPerRun,
        @Nullable String ciRunnerManagerCapCleanupBacklogLimit,
        @Nullable String ciRunnerManagerCreationCeiling,
        @Nullable String ciStaleRunnerManagersCleanupDeletionsPerRun,
        @Nullable String ciStaleRunnerManagersCleanupBacklogLimit,
        @Nullable String ciMaxTotalYamlSizeBytes,
        @Nullable List<String> ciCdCatalogProjectsAllowlist,
        @Nullable String ciCdCatalogProjectsAllowlistRaw,
        @Nullable String ciMinutesUsageProjectsPerMinuteLimit,
        @Nullable String ciMinutesUsageProjectsPerHourLimit,
        @Nullable String ciTelemetryOtelEndpoint,
        @Nullable String ciJobTelemetrySamplingRate,
        @Nullable String ciMaxJobCandidatesPerPipeline) {}
