package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSettingsUpdateCiBuilder {

    private Integer ciLintLimitPerUser;
    private Integer ciMaxIncludes;
    private Integer ciMaxCachesPerJob;
    private Integer ciMaxRunnerManagersPerRunner;
    private Integer ciRunnerManagerCapDeletionsPerRun;
    private Integer ciRunnerManagerCapCleanupBacklogLimit;
    private Integer ciRunnerManagerCreationCeiling;
    private Integer ciStaleRunnerManagersCleanupDeletionsPerRun;
    private Integer ciStaleRunnerManagersCleanupBacklogLimit;
    private Boolean ciLintApiRequireAuthentication;
    private Boolean ciJobLiveTraceEnabled;
    private Integer ciJobTraceUpdateInterval;
    private Integer ciJobTraceUpdateIntervalWhenBeingWatched;
    private String ciDeletePipelinesInSecondsLimitHumanReadable;
    private String ciMaxTotalYamlSizeBytes;
    private String ciPartitionsInSecondsLimit;
    private String ciPartitionsInSecondsLimitHumanReadable;
    private Integer ciMinutesUsageProjectsPerMinuteLimit;
    private Integer ciMinutesUsageProjectsPerHourLimit;
    private String ciTelemetryOtelEndpoint;
    private Double ciJobTelemetrySamplingRate;
    private String ciCdCatalogProjectsAllowlist;
    private String ciCdCatalogProjectsAllowlistRaw;
    private Integer ciMaxJobCandidatesPerPipeline;

    private GitLabSettingsUpdateCiBuilder() {}

    public static GitLabSettingsUpdateCiBuilder builder() {
        return new GitLabSettingsUpdateCiBuilder();
    }

    public static GitLabSettingsUpdateCiBuilder builder(final GitLabSettingsUpdateCi from) {
        return new GitLabSettingsUpdateCiBuilder()
                .ciLintLimitPerUser(from.ciLintLimitPerUser())
                .ciMaxIncludes(from.ciMaxIncludes())
                .ciMaxCachesPerJob(from.ciMaxCachesPerJob())
                .ciMaxRunnerManagersPerRunner(from.ciMaxRunnerManagersPerRunner())
                .ciRunnerManagerCapDeletionsPerRun(from.ciRunnerManagerCapDeletionsPerRun())
                .ciRunnerManagerCapCleanupBacklogLimit(from.ciRunnerManagerCapCleanupBacklogLimit())
                .ciRunnerManagerCreationCeiling(from.ciRunnerManagerCreationCeiling())
                .ciStaleRunnerManagersCleanupDeletionsPerRun(from.ciStaleRunnerManagersCleanupDeletionsPerRun())
                .ciStaleRunnerManagersCleanupBacklogLimit(from.ciStaleRunnerManagersCleanupBacklogLimit())
                .ciLintApiRequireAuthentication(from.ciLintApiRequireAuthentication())
                .ciJobLiveTraceEnabled(from.ciJobLiveTraceEnabled())
                .ciJobTraceUpdateInterval(from.ciJobTraceUpdateInterval())
                .ciJobTraceUpdateIntervalWhenBeingWatched(from.ciJobTraceUpdateIntervalWhenBeingWatched())
                .ciDeletePipelinesInSecondsLimitHumanReadable(from.ciDeletePipelinesInSecondsLimitHumanReadable())
                .ciMaxTotalYamlSizeBytes(from.ciMaxTotalYamlSizeBytes())
                .ciPartitionsInSecondsLimit(from.ciPartitionsInSecondsLimit())
                .ciPartitionsInSecondsLimitHumanReadable(from.ciPartitionsInSecondsLimitHumanReadable())
                .ciMinutesUsageProjectsPerMinuteLimit(from.ciMinutesUsageProjectsPerMinuteLimit())
                .ciMinutesUsageProjectsPerHourLimit(from.ciMinutesUsageProjectsPerHourLimit())
                .ciTelemetryOtelEndpoint(from.ciTelemetryOtelEndpoint())
                .ciJobTelemetrySamplingRate(from.ciJobTelemetrySamplingRate())
                .ciCdCatalogProjectsAllowlist(from.ciCdCatalogProjectsAllowlist())
                .ciCdCatalogProjectsAllowlistRaw(from.ciCdCatalogProjectsAllowlistRaw())
                .ciMaxJobCandidatesPerPipeline(from.ciMaxJobCandidatesPerPipeline());
    }

    public GitLabSettingsUpdateCiBuilder ciLintLimitPerUser(final Integer ciLintLimitPerUser) {
        this.ciLintLimitPerUser = ciLintLimitPerUser;
        return this;
    }

    public GitLabSettingsUpdateCiBuilder ciMaxIncludes(final Integer ciMaxIncludes) {
        this.ciMaxIncludes = ciMaxIncludes;
        return this;
    }

    public GitLabSettingsUpdateCiBuilder ciMaxCachesPerJob(final Integer ciMaxCachesPerJob) {
        this.ciMaxCachesPerJob = ciMaxCachesPerJob;
        return this;
    }

    public GitLabSettingsUpdateCiBuilder ciMaxRunnerManagersPerRunner(final Integer ciMaxRunnerManagersPerRunner) {
        this.ciMaxRunnerManagersPerRunner = ciMaxRunnerManagersPerRunner;
        return this;
    }

    public GitLabSettingsUpdateCiBuilder ciRunnerManagerCapDeletionsPerRun(final Integer ciRunnerManagerCapDeletionsPerRun) {
        this.ciRunnerManagerCapDeletionsPerRun = ciRunnerManagerCapDeletionsPerRun;
        return this;
    }

    public GitLabSettingsUpdateCiBuilder ciRunnerManagerCapCleanupBacklogLimit(final Integer ciRunnerManagerCapCleanupBacklogLimit) {
        this.ciRunnerManagerCapCleanupBacklogLimit = ciRunnerManagerCapCleanupBacklogLimit;
        return this;
    }

    public GitLabSettingsUpdateCiBuilder ciRunnerManagerCreationCeiling(final Integer ciRunnerManagerCreationCeiling) {
        this.ciRunnerManagerCreationCeiling = ciRunnerManagerCreationCeiling;
        return this;
    }

    public GitLabSettingsUpdateCiBuilder ciStaleRunnerManagersCleanupDeletionsPerRun(final Integer ciStaleRunnerManagersCleanupDeletionsPerRun) {
        this.ciStaleRunnerManagersCleanupDeletionsPerRun = ciStaleRunnerManagersCleanupDeletionsPerRun;
        return this;
    }

    public GitLabSettingsUpdateCiBuilder ciStaleRunnerManagersCleanupBacklogLimit(final Integer ciStaleRunnerManagersCleanupBacklogLimit) {
        this.ciStaleRunnerManagersCleanupBacklogLimit = ciStaleRunnerManagersCleanupBacklogLimit;
        return this;
    }

    public GitLabSettingsUpdateCiBuilder ciLintApiRequireAuthentication(final Boolean ciLintApiRequireAuthentication) {
        this.ciLintApiRequireAuthentication = ciLintApiRequireAuthentication;
        return this;
    }

    public GitLabSettingsUpdateCiBuilder ciJobLiveTraceEnabled(final Boolean ciJobLiveTraceEnabled) {
        this.ciJobLiveTraceEnabled = ciJobLiveTraceEnabled;
        return this;
    }

    public GitLabSettingsUpdateCiBuilder ciJobTraceUpdateInterval(final Integer ciJobTraceUpdateInterval) {
        this.ciJobTraceUpdateInterval = ciJobTraceUpdateInterval;
        return this;
    }

    public GitLabSettingsUpdateCiBuilder ciJobTraceUpdateIntervalWhenBeingWatched(final Integer ciJobTraceUpdateIntervalWhenBeingWatched) {
        this.ciJobTraceUpdateIntervalWhenBeingWatched = ciJobTraceUpdateIntervalWhenBeingWatched;
        return this;
    }

    public GitLabSettingsUpdateCiBuilder ciDeletePipelinesInSecondsLimitHumanReadable(final String ciDeletePipelinesInSecondsLimitHumanReadable) {
        this.ciDeletePipelinesInSecondsLimitHumanReadable = ciDeletePipelinesInSecondsLimitHumanReadable;
        return this;
    }

    public GitLabSettingsUpdateCiBuilder ciMaxTotalYamlSizeBytes(final String ciMaxTotalYamlSizeBytes) {
        this.ciMaxTotalYamlSizeBytes = ciMaxTotalYamlSizeBytes;
        return this;
    }

    public GitLabSettingsUpdateCiBuilder ciPartitionsInSecondsLimit(final String ciPartitionsInSecondsLimit) {
        this.ciPartitionsInSecondsLimit = ciPartitionsInSecondsLimit;
        return this;
    }

    public GitLabSettingsUpdateCiBuilder ciPartitionsInSecondsLimitHumanReadable(final String ciPartitionsInSecondsLimitHumanReadable) {
        this.ciPartitionsInSecondsLimitHumanReadable = ciPartitionsInSecondsLimitHumanReadable;
        return this;
    }

    public GitLabSettingsUpdateCiBuilder ciMinutesUsageProjectsPerMinuteLimit(final Integer ciMinutesUsageProjectsPerMinuteLimit) {
        this.ciMinutesUsageProjectsPerMinuteLimit = ciMinutesUsageProjectsPerMinuteLimit;
        return this;
    }

    public GitLabSettingsUpdateCiBuilder ciMinutesUsageProjectsPerHourLimit(final Integer ciMinutesUsageProjectsPerHourLimit) {
        this.ciMinutesUsageProjectsPerHourLimit = ciMinutesUsageProjectsPerHourLimit;
        return this;
    }

    public GitLabSettingsUpdateCiBuilder ciTelemetryOtelEndpoint(final String ciTelemetryOtelEndpoint) {
        this.ciTelemetryOtelEndpoint = ciTelemetryOtelEndpoint;
        return this;
    }

    public GitLabSettingsUpdateCiBuilder ciJobTelemetrySamplingRate(final Double ciJobTelemetrySamplingRate) {
        this.ciJobTelemetrySamplingRate = ciJobTelemetrySamplingRate;
        return this;
    }

    public GitLabSettingsUpdateCiBuilder ciCdCatalogProjectsAllowlist(final String ciCdCatalogProjectsAllowlist) {
        this.ciCdCatalogProjectsAllowlist = ciCdCatalogProjectsAllowlist;
        return this;
    }

    public GitLabSettingsUpdateCiBuilder ciCdCatalogProjectsAllowlistRaw(final String ciCdCatalogProjectsAllowlistRaw) {
        this.ciCdCatalogProjectsAllowlistRaw = ciCdCatalogProjectsAllowlistRaw;
        return this;
    }

    public GitLabSettingsUpdateCiBuilder ciMaxJobCandidatesPerPipeline(final Integer ciMaxJobCandidatesPerPipeline) {
        this.ciMaxJobCandidatesPerPipeline = ciMaxJobCandidatesPerPipeline;
        return this;
    }

    public GitLabSettingsUpdateCi build() {
        return new GitLabSettingsUpdateCi(ciLintLimitPerUser, ciMaxIncludes, ciMaxCachesPerJob, ciMaxRunnerManagersPerRunner, ciRunnerManagerCapDeletionsPerRun, ciRunnerManagerCapCleanupBacklogLimit, ciRunnerManagerCreationCeiling, ciStaleRunnerManagersCleanupDeletionsPerRun, ciStaleRunnerManagersCleanupBacklogLimit, ciLintApiRequireAuthentication, ciJobLiveTraceEnabled, ciJobTraceUpdateInterval, ciJobTraceUpdateIntervalWhenBeingWatched, ciDeletePipelinesInSecondsLimitHumanReadable, ciMaxTotalYamlSizeBytes, ciPartitionsInSecondsLimit, ciPartitionsInSecondsLimitHumanReadable, ciMinutesUsageProjectsPerMinuteLimit, ciMinutesUsageProjectsPerHourLimit, ciTelemetryOtelEndpoint, ciJobTelemetrySamplingRate, ciCdCatalogProjectsAllowlist, ciCdCatalogProjectsAllowlistRaw, ciMaxJobCandidatesPerPipeline);
    }
}
