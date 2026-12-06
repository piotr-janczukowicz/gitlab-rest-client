package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabApplicationSettingZoektBuilder {

    private String zoektIndexingEnabled;
    private String zoektSearchEnabled;
    private String zoektIndexingPaused;
    private String zoektAutoIndexRootNamespace;
    private String zoektCacheResponse;
    private String zoektCpuToTasksRatio;
    private String zoektForceReindexingPercentage;
    private String zoektIndexingParallelism;
    private String zoektRolloutBatchSize;
    private String zoektLostNodeThreshold;
    private String zoektIndexingTimeout;
    private String zoektMaximumFiles;
    private String zoektIndexedFileSizeLimit;
    private String zoektTrigramMax;
    private String zoektRolloutRetryInterval;
    private String zoektDefaultNumberOfReplicas;
    private String zoektMaxProjectsForLegacySearch;
    private String zoektMaxRestarts15m;
    private String zoektInitialIndexingLimit;

    private GitLabApplicationSettingZoektBuilder() {}

    public static GitLabApplicationSettingZoektBuilder builder() {
        return new GitLabApplicationSettingZoektBuilder();
    }

    public static GitLabApplicationSettingZoektBuilder builder(final GitLabApplicationSettingZoekt from) {
        return new GitLabApplicationSettingZoektBuilder()
                .zoektIndexingEnabled(from.zoektIndexingEnabled())
                .zoektSearchEnabled(from.zoektSearchEnabled())
                .zoektIndexingPaused(from.zoektIndexingPaused())
                .zoektAutoIndexRootNamespace(from.zoektAutoIndexRootNamespace())
                .zoektCacheResponse(from.zoektCacheResponse())
                .zoektCpuToTasksRatio(from.zoektCpuToTasksRatio())
                .zoektForceReindexingPercentage(from.zoektForceReindexingPercentage())
                .zoektIndexingParallelism(from.zoektIndexingParallelism())
                .zoektRolloutBatchSize(from.zoektRolloutBatchSize())
                .zoektLostNodeThreshold(from.zoektLostNodeThreshold())
                .zoektIndexingTimeout(from.zoektIndexingTimeout())
                .zoektMaximumFiles(from.zoektMaximumFiles())
                .zoektIndexedFileSizeLimit(from.zoektIndexedFileSizeLimit())
                .zoektTrigramMax(from.zoektTrigramMax())
                .zoektRolloutRetryInterval(from.zoektRolloutRetryInterval())
                .zoektDefaultNumberOfReplicas(from.zoektDefaultNumberOfReplicas())
                .zoektMaxProjectsForLegacySearch(from.zoektMaxProjectsForLegacySearch())
                .zoektMaxRestarts15m(from.zoektMaxRestarts15m())
                .zoektInitialIndexingLimit(from.zoektInitialIndexingLimit());
    }

    public GitLabApplicationSettingZoektBuilder zoektIndexingEnabled(final String zoektIndexingEnabled) {
        this.zoektIndexingEnabled = zoektIndexingEnabled;
        return this;
    }

    public GitLabApplicationSettingZoektBuilder zoektSearchEnabled(final String zoektSearchEnabled) {
        this.zoektSearchEnabled = zoektSearchEnabled;
        return this;
    }

    public GitLabApplicationSettingZoektBuilder zoektIndexingPaused(final String zoektIndexingPaused) {
        this.zoektIndexingPaused = zoektIndexingPaused;
        return this;
    }

    public GitLabApplicationSettingZoektBuilder zoektAutoIndexRootNamespace(final String zoektAutoIndexRootNamespace) {
        this.zoektAutoIndexRootNamespace = zoektAutoIndexRootNamespace;
        return this;
    }

    public GitLabApplicationSettingZoektBuilder zoektCacheResponse(final String zoektCacheResponse) {
        this.zoektCacheResponse = zoektCacheResponse;
        return this;
    }

    public GitLabApplicationSettingZoektBuilder zoektCpuToTasksRatio(final String zoektCpuToTasksRatio) {
        this.zoektCpuToTasksRatio = zoektCpuToTasksRatio;
        return this;
    }

    public GitLabApplicationSettingZoektBuilder zoektForceReindexingPercentage(final String zoektForceReindexingPercentage) {
        this.zoektForceReindexingPercentage = zoektForceReindexingPercentage;
        return this;
    }

    public GitLabApplicationSettingZoektBuilder zoektIndexingParallelism(final String zoektIndexingParallelism) {
        this.zoektIndexingParallelism = zoektIndexingParallelism;
        return this;
    }

    public GitLabApplicationSettingZoektBuilder zoektRolloutBatchSize(final String zoektRolloutBatchSize) {
        this.zoektRolloutBatchSize = zoektRolloutBatchSize;
        return this;
    }

    public GitLabApplicationSettingZoektBuilder zoektLostNodeThreshold(final String zoektLostNodeThreshold) {
        this.zoektLostNodeThreshold = zoektLostNodeThreshold;
        return this;
    }

    public GitLabApplicationSettingZoektBuilder zoektIndexingTimeout(final String zoektIndexingTimeout) {
        this.zoektIndexingTimeout = zoektIndexingTimeout;
        return this;
    }

    public GitLabApplicationSettingZoektBuilder zoektMaximumFiles(final String zoektMaximumFiles) {
        this.zoektMaximumFiles = zoektMaximumFiles;
        return this;
    }

    public GitLabApplicationSettingZoektBuilder zoektIndexedFileSizeLimit(final String zoektIndexedFileSizeLimit) {
        this.zoektIndexedFileSizeLimit = zoektIndexedFileSizeLimit;
        return this;
    }

    public GitLabApplicationSettingZoektBuilder zoektTrigramMax(final String zoektTrigramMax) {
        this.zoektTrigramMax = zoektTrigramMax;
        return this;
    }

    public GitLabApplicationSettingZoektBuilder zoektRolloutRetryInterval(final String zoektRolloutRetryInterval) {
        this.zoektRolloutRetryInterval = zoektRolloutRetryInterval;
        return this;
    }

    public GitLabApplicationSettingZoektBuilder zoektDefaultNumberOfReplicas(final String zoektDefaultNumberOfReplicas) {
        this.zoektDefaultNumberOfReplicas = zoektDefaultNumberOfReplicas;
        return this;
    }

    public GitLabApplicationSettingZoektBuilder zoektMaxProjectsForLegacySearch(final String zoektMaxProjectsForLegacySearch) {
        this.zoektMaxProjectsForLegacySearch = zoektMaxProjectsForLegacySearch;
        return this;
    }

    public GitLabApplicationSettingZoektBuilder zoektMaxRestarts15m(final String zoektMaxRestarts15m) {
        this.zoektMaxRestarts15m = zoektMaxRestarts15m;
        return this;
    }

    public GitLabApplicationSettingZoektBuilder zoektInitialIndexingLimit(final String zoektInitialIndexingLimit) {
        this.zoektInitialIndexingLimit = zoektInitialIndexingLimit;
        return this;
    }

    public GitLabApplicationSettingZoekt build() {
        return new GitLabApplicationSettingZoekt(zoektIndexingEnabled, zoektSearchEnabled, zoektIndexingPaused, zoektAutoIndexRootNamespace, zoektCacheResponse, zoektCpuToTasksRatio, zoektForceReindexingPercentage, zoektIndexingParallelism, zoektRolloutBatchSize, zoektLostNodeThreshold, zoektIndexingTimeout, zoektMaximumFiles, zoektIndexedFileSizeLimit, zoektTrigramMax, zoektRolloutRetryInterval, zoektDefaultNumberOfReplicas, zoektMaxProjectsForLegacySearch, zoektMaxRestarts15m, zoektInitialIndexingLimit);
    }
}
