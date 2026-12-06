package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabApplicationSettingElasticsearchBuilder {

    private String elasticsearchAwsAccessKey;
    private String elasticsearchAwsRegion;
    private String elasticsearchAwsRoleArn;
    private String elasticsearchAwsSecretAccessKey;
    private String elasticsearchAws;
    private String elasticsearchClientAdapter;
    private String elasticsearchClientRequestTimeout;
    private String elasticsearchIndexedFieldLengthLimit;
    private String elasticsearchIndexedFileSizeLimitKb;
    private String elasticsearchIndexingTimeoutMinutes;
    private String elasticsearchIndexing;
    private String elasticsearchRequeueWorkers;
    private String elasticsearchLimitIndexing;
    private String elasticsearchWorkerNumberOfShards;
    private String elasticsearchMaxBulkConcurrency;
    private String elasticsearchMaxBulkSizeMb;
    private String elasticsearchMaxCodeIndexingConcurrency;
    private List<Long> elasticsearchNamespaceIds;
    private String elasticsearchPauseIndexing;
    private String elasticsearchAdvancedSearchPauseIndexing;
    private List<Long> elasticsearchProjectIds;
    private String elasticsearchRetryOnFailure;
    private String elasticsearchReplicas;
    private String elasticsearchSearch;
    private String elasticsearchShards;
    private List<String> elasticsearchUrl;
    private String elasticsearchUsername;
    private String elasticsearchPassword;
    private String elasticsearchAnalyzersSmartcnEnabled;
    private String elasticsearchAnalyzersSmartcnSearch;
    private String elasticsearchAnalyzersKuromojiEnabled;
    private String elasticsearchAnalyzersKuromojiSearch;
    private String elasticsearchCodeScope;
    private List<GitLabElasticIndexSetting> elasticsearchIndexSettings;

    private GitLabApplicationSettingElasticsearchBuilder() {}

    public static GitLabApplicationSettingElasticsearchBuilder builder() {
        return new GitLabApplicationSettingElasticsearchBuilder();
    }

    public static GitLabApplicationSettingElasticsearchBuilder builder(final GitLabApplicationSettingElasticsearch from) {
        return new GitLabApplicationSettingElasticsearchBuilder()
                .elasticsearchAwsAccessKey(from.elasticsearchAwsAccessKey())
                .elasticsearchAwsRegion(from.elasticsearchAwsRegion())
                .elasticsearchAwsRoleArn(from.elasticsearchAwsRoleArn())
                .elasticsearchAwsSecretAccessKey(from.elasticsearchAwsSecretAccessKey())
                .elasticsearchAws(from.elasticsearchAws())
                .elasticsearchClientAdapter(from.elasticsearchClientAdapter())
                .elasticsearchClientRequestTimeout(from.elasticsearchClientRequestTimeout())
                .elasticsearchIndexedFieldLengthLimit(from.elasticsearchIndexedFieldLengthLimit())
                .elasticsearchIndexedFileSizeLimitKb(from.elasticsearchIndexedFileSizeLimitKb())
                .elasticsearchIndexingTimeoutMinutes(from.elasticsearchIndexingTimeoutMinutes())
                .elasticsearchIndexing(from.elasticsearchIndexing())
                .elasticsearchRequeueWorkers(from.elasticsearchRequeueWorkers())
                .elasticsearchLimitIndexing(from.elasticsearchLimitIndexing())
                .elasticsearchWorkerNumberOfShards(from.elasticsearchWorkerNumberOfShards())
                .elasticsearchMaxBulkConcurrency(from.elasticsearchMaxBulkConcurrency())
                .elasticsearchMaxBulkSizeMb(from.elasticsearchMaxBulkSizeMb())
                .elasticsearchMaxCodeIndexingConcurrency(from.elasticsearchMaxCodeIndexingConcurrency())
                .elasticsearchNamespaceIds(from.elasticsearchNamespaceIds())
                .elasticsearchPauseIndexing(from.elasticsearchPauseIndexing())
                .elasticsearchAdvancedSearchPauseIndexing(from.elasticsearchAdvancedSearchPauseIndexing())
                .elasticsearchProjectIds(from.elasticsearchProjectIds())
                .elasticsearchRetryOnFailure(from.elasticsearchRetryOnFailure())
                .elasticsearchReplicas(from.elasticsearchReplicas())
                .elasticsearchSearch(from.elasticsearchSearch())
                .elasticsearchShards(from.elasticsearchShards())
                .elasticsearchUrl(from.elasticsearchUrl())
                .elasticsearchUsername(from.elasticsearchUsername())
                .elasticsearchPassword(from.elasticsearchPassword())
                .elasticsearchAnalyzersSmartcnEnabled(from.elasticsearchAnalyzersSmartcnEnabled())
                .elasticsearchAnalyzersSmartcnSearch(from.elasticsearchAnalyzersSmartcnSearch())
                .elasticsearchAnalyzersKuromojiEnabled(from.elasticsearchAnalyzersKuromojiEnabled())
                .elasticsearchAnalyzersKuromojiSearch(from.elasticsearchAnalyzersKuromojiSearch())
                .elasticsearchCodeScope(from.elasticsearchCodeScope())
                .elasticsearchIndexSettings(from.elasticsearchIndexSettings());
    }

    public GitLabApplicationSettingElasticsearchBuilder elasticsearchAwsAccessKey(final String elasticsearchAwsAccessKey) {
        this.elasticsearchAwsAccessKey = elasticsearchAwsAccessKey;
        return this;
    }

    public GitLabApplicationSettingElasticsearchBuilder elasticsearchAwsRegion(final String elasticsearchAwsRegion) {
        this.elasticsearchAwsRegion = elasticsearchAwsRegion;
        return this;
    }

    public GitLabApplicationSettingElasticsearchBuilder elasticsearchAwsRoleArn(final String elasticsearchAwsRoleArn) {
        this.elasticsearchAwsRoleArn = elasticsearchAwsRoleArn;
        return this;
    }

    public GitLabApplicationSettingElasticsearchBuilder elasticsearchAwsSecretAccessKey(final String elasticsearchAwsSecretAccessKey) {
        this.elasticsearchAwsSecretAccessKey = elasticsearchAwsSecretAccessKey;
        return this;
    }

    public GitLabApplicationSettingElasticsearchBuilder elasticsearchAws(final String elasticsearchAws) {
        this.elasticsearchAws = elasticsearchAws;
        return this;
    }

    public GitLabApplicationSettingElasticsearchBuilder elasticsearchClientAdapter(final String elasticsearchClientAdapter) {
        this.elasticsearchClientAdapter = elasticsearchClientAdapter;
        return this;
    }

    public GitLabApplicationSettingElasticsearchBuilder elasticsearchClientRequestTimeout(final String elasticsearchClientRequestTimeout) {
        this.elasticsearchClientRequestTimeout = elasticsearchClientRequestTimeout;
        return this;
    }

    public GitLabApplicationSettingElasticsearchBuilder elasticsearchIndexedFieldLengthLimit(final String elasticsearchIndexedFieldLengthLimit) {
        this.elasticsearchIndexedFieldLengthLimit = elasticsearchIndexedFieldLengthLimit;
        return this;
    }

    public GitLabApplicationSettingElasticsearchBuilder elasticsearchIndexedFileSizeLimitKb(final String elasticsearchIndexedFileSizeLimitKb) {
        this.elasticsearchIndexedFileSizeLimitKb = elasticsearchIndexedFileSizeLimitKb;
        return this;
    }

    public GitLabApplicationSettingElasticsearchBuilder elasticsearchIndexingTimeoutMinutes(final String elasticsearchIndexingTimeoutMinutes) {
        this.elasticsearchIndexingTimeoutMinutes = elasticsearchIndexingTimeoutMinutes;
        return this;
    }

    public GitLabApplicationSettingElasticsearchBuilder elasticsearchIndexing(final String elasticsearchIndexing) {
        this.elasticsearchIndexing = elasticsearchIndexing;
        return this;
    }

    public GitLabApplicationSettingElasticsearchBuilder elasticsearchRequeueWorkers(final String elasticsearchRequeueWorkers) {
        this.elasticsearchRequeueWorkers = elasticsearchRequeueWorkers;
        return this;
    }

    public GitLabApplicationSettingElasticsearchBuilder elasticsearchLimitIndexing(final String elasticsearchLimitIndexing) {
        this.elasticsearchLimitIndexing = elasticsearchLimitIndexing;
        return this;
    }

    public GitLabApplicationSettingElasticsearchBuilder elasticsearchWorkerNumberOfShards(final String elasticsearchWorkerNumberOfShards) {
        this.elasticsearchWorkerNumberOfShards = elasticsearchWorkerNumberOfShards;
        return this;
    }

    public GitLabApplicationSettingElasticsearchBuilder elasticsearchMaxBulkConcurrency(final String elasticsearchMaxBulkConcurrency) {
        this.elasticsearchMaxBulkConcurrency = elasticsearchMaxBulkConcurrency;
        return this;
    }

    public GitLabApplicationSettingElasticsearchBuilder elasticsearchMaxBulkSizeMb(final String elasticsearchMaxBulkSizeMb) {
        this.elasticsearchMaxBulkSizeMb = elasticsearchMaxBulkSizeMb;
        return this;
    }

    public GitLabApplicationSettingElasticsearchBuilder elasticsearchMaxCodeIndexingConcurrency(final String elasticsearchMaxCodeIndexingConcurrency) {
        this.elasticsearchMaxCodeIndexingConcurrency = elasticsearchMaxCodeIndexingConcurrency;
        return this;
    }

    public GitLabApplicationSettingElasticsearchBuilder elasticsearchNamespaceIds(final List<Long> elasticsearchNamespaceIds) {
        this.elasticsearchNamespaceIds = elasticsearchNamespaceIds;
        return this;
    }

    public GitLabApplicationSettingElasticsearchBuilder elasticsearchPauseIndexing(final String elasticsearchPauseIndexing) {
        this.elasticsearchPauseIndexing = elasticsearchPauseIndexing;
        return this;
    }

    public GitLabApplicationSettingElasticsearchBuilder elasticsearchAdvancedSearchPauseIndexing(final String elasticsearchAdvancedSearchPauseIndexing) {
        this.elasticsearchAdvancedSearchPauseIndexing = elasticsearchAdvancedSearchPauseIndexing;
        return this;
    }

    public GitLabApplicationSettingElasticsearchBuilder elasticsearchProjectIds(final List<Long> elasticsearchProjectIds) {
        this.elasticsearchProjectIds = elasticsearchProjectIds;
        return this;
    }

    public GitLabApplicationSettingElasticsearchBuilder elasticsearchRetryOnFailure(final String elasticsearchRetryOnFailure) {
        this.elasticsearchRetryOnFailure = elasticsearchRetryOnFailure;
        return this;
    }

    public GitLabApplicationSettingElasticsearchBuilder elasticsearchReplicas(final String elasticsearchReplicas) {
        this.elasticsearchReplicas = elasticsearchReplicas;
        return this;
    }

    public GitLabApplicationSettingElasticsearchBuilder elasticsearchSearch(final String elasticsearchSearch) {
        this.elasticsearchSearch = elasticsearchSearch;
        return this;
    }

    public GitLabApplicationSettingElasticsearchBuilder elasticsearchShards(final String elasticsearchShards) {
        this.elasticsearchShards = elasticsearchShards;
        return this;
    }

    public GitLabApplicationSettingElasticsearchBuilder elasticsearchUrl(final List<String> elasticsearchUrl) {
        this.elasticsearchUrl = elasticsearchUrl;
        return this;
    }

    public GitLabApplicationSettingElasticsearchBuilder elasticsearchUsername(final String elasticsearchUsername) {
        this.elasticsearchUsername = elasticsearchUsername;
        return this;
    }

    public GitLabApplicationSettingElasticsearchBuilder elasticsearchPassword(final String elasticsearchPassword) {
        this.elasticsearchPassword = elasticsearchPassword;
        return this;
    }

    public GitLabApplicationSettingElasticsearchBuilder elasticsearchAnalyzersSmartcnEnabled(final String elasticsearchAnalyzersSmartcnEnabled) {
        this.elasticsearchAnalyzersSmartcnEnabled = elasticsearchAnalyzersSmartcnEnabled;
        return this;
    }

    public GitLabApplicationSettingElasticsearchBuilder elasticsearchAnalyzersSmartcnSearch(final String elasticsearchAnalyzersSmartcnSearch) {
        this.elasticsearchAnalyzersSmartcnSearch = elasticsearchAnalyzersSmartcnSearch;
        return this;
    }

    public GitLabApplicationSettingElasticsearchBuilder elasticsearchAnalyzersKuromojiEnabled(final String elasticsearchAnalyzersKuromojiEnabled) {
        this.elasticsearchAnalyzersKuromojiEnabled = elasticsearchAnalyzersKuromojiEnabled;
        return this;
    }

    public GitLabApplicationSettingElasticsearchBuilder elasticsearchAnalyzersKuromojiSearch(final String elasticsearchAnalyzersKuromojiSearch) {
        this.elasticsearchAnalyzersKuromojiSearch = elasticsearchAnalyzersKuromojiSearch;
        return this;
    }

    public GitLabApplicationSettingElasticsearchBuilder elasticsearchCodeScope(final String elasticsearchCodeScope) {
        this.elasticsearchCodeScope = elasticsearchCodeScope;
        return this;
    }

    public GitLabApplicationSettingElasticsearchBuilder elasticsearchIndexSettings(final List<GitLabElasticIndexSetting> elasticsearchIndexSettings) {
        this.elasticsearchIndexSettings = elasticsearchIndexSettings;
        return this;
    }

    public GitLabApplicationSettingElasticsearch build() {
        return new GitLabApplicationSettingElasticsearch(elasticsearchAwsAccessKey, elasticsearchAwsRegion, elasticsearchAwsRoleArn, elasticsearchAwsSecretAccessKey, elasticsearchAws, elasticsearchClientAdapter, elasticsearchClientRequestTimeout, elasticsearchIndexedFieldLengthLimit, elasticsearchIndexedFileSizeLimitKb, elasticsearchIndexingTimeoutMinutes, elasticsearchIndexing, elasticsearchRequeueWorkers, elasticsearchLimitIndexing, elasticsearchWorkerNumberOfShards, elasticsearchMaxBulkConcurrency, elasticsearchMaxBulkSizeMb, elasticsearchMaxCodeIndexingConcurrency, elasticsearchNamespaceIds, elasticsearchPauseIndexing, elasticsearchAdvancedSearchPauseIndexing, elasticsearchProjectIds, elasticsearchRetryOnFailure, elasticsearchReplicas, elasticsearchSearch, elasticsearchShards, elasticsearchUrl, elasticsearchUsername, elasticsearchPassword, elasticsearchAnalyzersSmartcnEnabled, elasticsearchAnalyzersSmartcnSearch, elasticsearchAnalyzersKuromojiEnabled, elasticsearchAnalyzersKuromojiSearch, elasticsearchCodeScope, elasticsearchIndexSettings);
    }
}
