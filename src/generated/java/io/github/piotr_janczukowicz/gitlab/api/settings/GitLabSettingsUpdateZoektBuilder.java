package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSettingsUpdateZoektBuilder {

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

    private GitLabSettingsUpdateZoektBuilder() {}

    public static GitLabSettingsUpdateZoektBuilder builder() {
        return new GitLabSettingsUpdateZoektBuilder();
    }

    public static GitLabSettingsUpdateZoektBuilder builder(final GitLabSettingsUpdateZoekt from) {
        return new GitLabSettingsUpdateZoektBuilder()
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

    public GitLabSettingsUpdateZoektBuilder zoektIndexingEnabled(final String zoektIndexingEnabled) {
        this.zoektIndexingEnabled = zoektIndexingEnabled;
        return this;
    }

    public GitLabSettingsUpdateZoektBuilder zoektSearchEnabled(final String zoektSearchEnabled) {
        this.zoektSearchEnabled = zoektSearchEnabled;
        return this;
    }

    public GitLabSettingsUpdateZoektBuilder zoektIndexingPaused(final String zoektIndexingPaused) {
        this.zoektIndexingPaused = zoektIndexingPaused;
        return this;
    }

    public GitLabSettingsUpdateZoektBuilder zoektAutoIndexRootNamespace(final String zoektAutoIndexRootNamespace) {
        this.zoektAutoIndexRootNamespace = zoektAutoIndexRootNamespace;
        return this;
    }

    public GitLabSettingsUpdateZoektBuilder zoektCacheResponse(final String zoektCacheResponse) {
        this.zoektCacheResponse = zoektCacheResponse;
        return this;
    }

    public GitLabSettingsUpdateZoektBuilder zoektCpuToTasksRatio(final String zoektCpuToTasksRatio) {
        this.zoektCpuToTasksRatio = zoektCpuToTasksRatio;
        return this;
    }

    public GitLabSettingsUpdateZoektBuilder zoektForceReindexingPercentage(final String zoektForceReindexingPercentage) {
        this.zoektForceReindexingPercentage = zoektForceReindexingPercentage;
        return this;
    }

    public GitLabSettingsUpdateZoektBuilder zoektIndexingParallelism(final String zoektIndexingParallelism) {
        this.zoektIndexingParallelism = zoektIndexingParallelism;
        return this;
    }

    public GitLabSettingsUpdateZoektBuilder zoektRolloutBatchSize(final String zoektRolloutBatchSize) {
        this.zoektRolloutBatchSize = zoektRolloutBatchSize;
        return this;
    }

    public GitLabSettingsUpdateZoektBuilder zoektLostNodeThreshold(final String zoektLostNodeThreshold) {
        this.zoektLostNodeThreshold = zoektLostNodeThreshold;
        return this;
    }

    public GitLabSettingsUpdateZoektBuilder zoektIndexingTimeout(final String zoektIndexingTimeout) {
        this.zoektIndexingTimeout = zoektIndexingTimeout;
        return this;
    }

    public GitLabSettingsUpdateZoektBuilder zoektMaximumFiles(final String zoektMaximumFiles) {
        this.zoektMaximumFiles = zoektMaximumFiles;
        return this;
    }

    public GitLabSettingsUpdateZoektBuilder zoektIndexedFileSizeLimit(final String zoektIndexedFileSizeLimit) {
        this.zoektIndexedFileSizeLimit = zoektIndexedFileSizeLimit;
        return this;
    }

    public GitLabSettingsUpdateZoektBuilder zoektTrigramMax(final String zoektTrigramMax) {
        this.zoektTrigramMax = zoektTrigramMax;
        return this;
    }

    public GitLabSettingsUpdateZoektBuilder zoektRolloutRetryInterval(final String zoektRolloutRetryInterval) {
        this.zoektRolloutRetryInterval = zoektRolloutRetryInterval;
        return this;
    }

    public GitLabSettingsUpdateZoektBuilder zoektDefaultNumberOfReplicas(final String zoektDefaultNumberOfReplicas) {
        this.zoektDefaultNumberOfReplicas = zoektDefaultNumberOfReplicas;
        return this;
    }

    public GitLabSettingsUpdateZoektBuilder zoektMaxProjectsForLegacySearch(final String zoektMaxProjectsForLegacySearch) {
        this.zoektMaxProjectsForLegacySearch = zoektMaxProjectsForLegacySearch;
        return this;
    }

    public GitLabSettingsUpdateZoektBuilder zoektMaxRestarts15m(final String zoektMaxRestarts15m) {
        this.zoektMaxRestarts15m = zoektMaxRestarts15m;
        return this;
    }

    public GitLabSettingsUpdateZoektBuilder zoektInitialIndexingLimit(final String zoektInitialIndexingLimit) {
        this.zoektInitialIndexingLimit = zoektInitialIndexingLimit;
        return this;
    }

    public GitLabSettingsUpdateZoekt build() {
        return new GitLabSettingsUpdateZoekt(zoektIndexingEnabled, zoektSearchEnabled, zoektIndexingPaused, zoektAutoIndexRootNamespace, zoektCacheResponse, zoektCpuToTasksRatio, zoektForceReindexingPercentage, zoektIndexingParallelism, zoektRolloutBatchSize, zoektLostNodeThreshold, zoektIndexingTimeout, zoektMaximumFiles, zoektIndexedFileSizeLimit, zoektTrigramMax, zoektRolloutRetryInterval, zoektDefaultNumberOfReplicas, zoektMaxProjectsForLegacySearch, zoektMaxRestarts15m, zoektInitialIndexingLimit);
    }
}
