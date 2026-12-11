package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabApplicationSettingCiBuilder {

    private String ciDeletePipelinesInSecondsLimitHumanReadable;
    private String ciJobLiveTraceEnabled;
    private Integer ciJobTraceUpdateInterval;
    private Integer ciJobTraceUpdateIntervalWhenBeingWatched;
    private String ciLintApiRequireAuthentication;
    private String ciPartitionsInSecondsLimitHumanReadable;
    private String ciLintLimitPerUser;
    private String ciMaxIncludes;
    private String ciMaxCachesPerJob;
    private String ciMaxRunnerManagersPerRunner;
    private String ciRunnerManagerCapDeletionsPerRun;
    private String ciRunnerManagerCapCleanupBacklogLimit;
    private String ciRunnerManagerCreationCeiling;
    private String ciStaleRunnerManagersCleanupDeletionsPerRun;
    private String ciStaleRunnerManagersCleanupBacklogLimit;
    private String ciMaxTotalYamlSizeBytes;
    private List<String> ciCdCatalogProjectsAllowlist;
    private String ciCdCatalogProjectsAllowlistRaw;
    private String ciMinutesUsageProjectsPerMinuteLimit;
    private String ciMinutesUsageProjectsPerHourLimit;
    private String ciTelemetryOtelEndpoint;
    private String ciJobTelemetrySamplingRate;
    private String ciMaxJobCandidatesPerPipeline;

    private GitLabApplicationSettingCiBuilder() {}

    public static GitLabApplicationSettingCiBuilder builder() {
        return new GitLabApplicationSettingCiBuilder();
    }

    public static GitLabApplicationSettingCiBuilder builder(final GitLabApplicationSettingCi from) {
        return new GitLabApplicationSettingCiBuilder()
                .ciDeletePipelinesInSecondsLimitHumanReadable(from.ciDeletePipelinesInSecondsLimitHumanReadable())
                .ciJobLiveTraceEnabled(from.ciJobLiveTraceEnabled())
                .ciJobTraceUpdateInterval(from.ciJobTraceUpdateInterval())
                .ciJobTraceUpdateIntervalWhenBeingWatched(from.ciJobTraceUpdateIntervalWhenBeingWatched())
                .ciLintApiRequireAuthentication(from.ciLintApiRequireAuthentication())
                .ciPartitionsInSecondsLimitHumanReadable(from.ciPartitionsInSecondsLimitHumanReadable())
                .ciLintLimitPerUser(from.ciLintLimitPerUser())
                .ciMaxIncludes(from.ciMaxIncludes())
                .ciMaxCachesPerJob(from.ciMaxCachesPerJob())
                .ciMaxRunnerManagersPerRunner(from.ciMaxRunnerManagersPerRunner())
                .ciRunnerManagerCapDeletionsPerRun(from.ciRunnerManagerCapDeletionsPerRun())
                .ciRunnerManagerCapCleanupBacklogLimit(from.ciRunnerManagerCapCleanupBacklogLimit())
                .ciRunnerManagerCreationCeiling(from.ciRunnerManagerCreationCeiling())
                .ciStaleRunnerManagersCleanupDeletionsPerRun(from.ciStaleRunnerManagersCleanupDeletionsPerRun())
                .ciStaleRunnerManagersCleanupBacklogLimit(from.ciStaleRunnerManagersCleanupBacklogLimit())
                .ciMaxTotalYamlSizeBytes(from.ciMaxTotalYamlSizeBytes())
                .ciCdCatalogProjectsAllowlist(from.ciCdCatalogProjectsAllowlist())
                .ciCdCatalogProjectsAllowlistRaw(from.ciCdCatalogProjectsAllowlistRaw())
                .ciMinutesUsageProjectsPerMinuteLimit(from.ciMinutesUsageProjectsPerMinuteLimit())
                .ciMinutesUsageProjectsPerHourLimit(from.ciMinutesUsageProjectsPerHourLimit())
                .ciTelemetryOtelEndpoint(from.ciTelemetryOtelEndpoint())
                .ciJobTelemetrySamplingRate(from.ciJobTelemetrySamplingRate())
                .ciMaxJobCandidatesPerPipeline(from.ciMaxJobCandidatesPerPipeline());
    }

    public GitLabApplicationSettingCiBuilder ciDeletePipelinesInSecondsLimitHumanReadable(final String ciDeletePipelinesInSecondsLimitHumanReadable) {
        this.ciDeletePipelinesInSecondsLimitHumanReadable = ciDeletePipelinesInSecondsLimitHumanReadable;
        return this;
    }

    public GitLabApplicationSettingCiBuilder ciJobLiveTraceEnabled(final String ciJobLiveTraceEnabled) {
        this.ciJobLiveTraceEnabled = ciJobLiveTraceEnabled;
        return this;
    }

    public GitLabApplicationSettingCiBuilder ciJobTraceUpdateInterval(final Integer ciJobTraceUpdateInterval) {
        this.ciJobTraceUpdateInterval = ciJobTraceUpdateInterval;
        return this;
    }

    public GitLabApplicationSettingCiBuilder ciJobTraceUpdateIntervalWhenBeingWatched(final Integer ciJobTraceUpdateIntervalWhenBeingWatched) {
        this.ciJobTraceUpdateIntervalWhenBeingWatched = ciJobTraceUpdateIntervalWhenBeingWatched;
        return this;
    }

    public GitLabApplicationSettingCiBuilder ciLintApiRequireAuthentication(final String ciLintApiRequireAuthentication) {
        this.ciLintApiRequireAuthentication = ciLintApiRequireAuthentication;
        return this;
    }

    public GitLabApplicationSettingCiBuilder ciPartitionsInSecondsLimitHumanReadable(final String ciPartitionsInSecondsLimitHumanReadable) {
        this.ciPartitionsInSecondsLimitHumanReadable = ciPartitionsInSecondsLimitHumanReadable;
        return this;
    }

    public GitLabApplicationSettingCiBuilder ciLintLimitPerUser(final String ciLintLimitPerUser) {
        this.ciLintLimitPerUser = ciLintLimitPerUser;
        return this;
    }

    public GitLabApplicationSettingCiBuilder ciMaxIncludes(final String ciMaxIncludes) {
        this.ciMaxIncludes = ciMaxIncludes;
        return this;
    }

    public GitLabApplicationSettingCiBuilder ciMaxCachesPerJob(final String ciMaxCachesPerJob) {
        this.ciMaxCachesPerJob = ciMaxCachesPerJob;
        return this;
    }

    public GitLabApplicationSettingCiBuilder ciMaxRunnerManagersPerRunner(final String ciMaxRunnerManagersPerRunner) {
        this.ciMaxRunnerManagersPerRunner = ciMaxRunnerManagersPerRunner;
        return this;
    }

    public GitLabApplicationSettingCiBuilder ciRunnerManagerCapDeletionsPerRun(final String ciRunnerManagerCapDeletionsPerRun) {
        this.ciRunnerManagerCapDeletionsPerRun = ciRunnerManagerCapDeletionsPerRun;
        return this;
    }

    public GitLabApplicationSettingCiBuilder ciRunnerManagerCapCleanupBacklogLimit(final String ciRunnerManagerCapCleanupBacklogLimit) {
        this.ciRunnerManagerCapCleanupBacklogLimit = ciRunnerManagerCapCleanupBacklogLimit;
        return this;
    }

    public GitLabApplicationSettingCiBuilder ciRunnerManagerCreationCeiling(final String ciRunnerManagerCreationCeiling) {
        this.ciRunnerManagerCreationCeiling = ciRunnerManagerCreationCeiling;
        return this;
    }

    public GitLabApplicationSettingCiBuilder ciStaleRunnerManagersCleanupDeletionsPerRun(final String ciStaleRunnerManagersCleanupDeletionsPerRun) {
        this.ciStaleRunnerManagersCleanupDeletionsPerRun = ciStaleRunnerManagersCleanupDeletionsPerRun;
        return this;
    }

    public GitLabApplicationSettingCiBuilder ciStaleRunnerManagersCleanupBacklogLimit(final String ciStaleRunnerManagersCleanupBacklogLimit) {
        this.ciStaleRunnerManagersCleanupBacklogLimit = ciStaleRunnerManagersCleanupBacklogLimit;
        return this;
    }

    public GitLabApplicationSettingCiBuilder ciMaxTotalYamlSizeBytes(final String ciMaxTotalYamlSizeBytes) {
        this.ciMaxTotalYamlSizeBytes = ciMaxTotalYamlSizeBytes;
        return this;
    }

    public GitLabApplicationSettingCiBuilder ciCdCatalogProjectsAllowlist(final List<String> ciCdCatalogProjectsAllowlist) {
        this.ciCdCatalogProjectsAllowlist = ciCdCatalogProjectsAllowlist;
        return this;
    }

    public GitLabApplicationSettingCiBuilder ciCdCatalogProjectsAllowlistRaw(final String ciCdCatalogProjectsAllowlistRaw) {
        this.ciCdCatalogProjectsAllowlistRaw = ciCdCatalogProjectsAllowlistRaw;
        return this;
    }

    public GitLabApplicationSettingCiBuilder ciMinutesUsageProjectsPerMinuteLimit(final String ciMinutesUsageProjectsPerMinuteLimit) {
        this.ciMinutesUsageProjectsPerMinuteLimit = ciMinutesUsageProjectsPerMinuteLimit;
        return this;
    }

    public GitLabApplicationSettingCiBuilder ciMinutesUsageProjectsPerHourLimit(final String ciMinutesUsageProjectsPerHourLimit) {
        this.ciMinutesUsageProjectsPerHourLimit = ciMinutesUsageProjectsPerHourLimit;
        return this;
    }

    public GitLabApplicationSettingCiBuilder ciTelemetryOtelEndpoint(final String ciTelemetryOtelEndpoint) {
        this.ciTelemetryOtelEndpoint = ciTelemetryOtelEndpoint;
        return this;
    }

    public GitLabApplicationSettingCiBuilder ciJobTelemetrySamplingRate(final String ciJobTelemetrySamplingRate) {
        this.ciJobTelemetrySamplingRate = ciJobTelemetrySamplingRate;
        return this;
    }

    public GitLabApplicationSettingCiBuilder ciMaxJobCandidatesPerPipeline(final String ciMaxJobCandidatesPerPipeline) {
        this.ciMaxJobCandidatesPerPipeline = ciMaxJobCandidatesPerPipeline;
        return this;
    }

    public GitLabApplicationSettingCi build() {
        return new GitLabApplicationSettingCi(ciDeletePipelinesInSecondsLimitHumanReadable, ciJobLiveTraceEnabled, ciJobTraceUpdateInterval, ciJobTraceUpdateIntervalWhenBeingWatched, ciLintApiRequireAuthentication, ciPartitionsInSecondsLimitHumanReadable, ciLintLimitPerUser, ciMaxIncludes, ciMaxCachesPerJob, ciMaxRunnerManagersPerRunner, ciRunnerManagerCapDeletionsPerRun, ciRunnerManagerCapCleanupBacklogLimit, ciRunnerManagerCreationCeiling, ciStaleRunnerManagersCleanupDeletionsPerRun, ciStaleRunnerManagersCleanupBacklogLimit, ciMaxTotalYamlSizeBytes, ciCdCatalogProjectsAllowlist, ciCdCatalogProjectsAllowlistRaw, ciMinutesUsageProjectsPerMinuteLimit, ciMinutesUsageProjectsPerHourLimit, ciTelemetryOtelEndpoint, ciJobTelemetrySamplingRate, ciMaxJobCandidatesPerPipeline);
    }
}
