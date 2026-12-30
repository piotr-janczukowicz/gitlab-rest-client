package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabSettingsUpdateElasticsearchBuilder {

    private Boolean elasticsearchAws;
    private String elasticsearchAwsAccessKey;
    private String elasticsearchAwsRegion;
    private String elasticsearchAwsSecretAccessKey;
    private Boolean elasticsearchIndexing;
    private Boolean elasticsearchSearch;
    private Boolean elasticsearchPauseIndexing;
    private Boolean elasticsearchAdvancedSearchPauseIndexing;
    private String elasticsearchUrl;
    private String elasticsearchUsername;
    private String elasticsearchPassword;
    private Boolean elasticsearchLimitIndexing;
    private List<Long> elasticsearchNamespaceIds;
    private List<Long> elasticsearchProjectIds;
    private String elasticsearchClientAdapter;
    private Integer elasticsearchIndexedFieldLengthLimit;
    private Integer elasticsearchIndexedFileSizeLimitKb;
    private Integer elasticsearchMaxBulkConcurrency;
    private Integer elasticsearchMaxBulkSizeMb;
    private Integer elasticsearchMaxCodeIndexingConcurrency;
    private GitLabSettingsUpdateElasticsearchReplicas elasticsearchReplicas;
    private Boolean elasticsearchRequeueWorkers;
    private Integer elasticsearchRetryOnFailure;
    private GitLabSettingsUpdateElasticsearchShards elasticsearchShards;
    private Integer elasticsearchWorkerNumberOfShards;
    private String elasticsearchAwsRoleArn;
    private String elasticsearchClientRequestTimeout;
    private String elasticsearchIndexingTimeoutMinutes;
    private String elasticsearchAnalyzersSmartcnEnabled;
    private String elasticsearchAnalyzersSmartcnSearch;
    private String elasticsearchAnalyzersKuromojiEnabled;
    private String elasticsearchAnalyzersKuromojiSearch;
    private String elasticsearchCodeScope;

    private GitLabSettingsUpdateElasticsearchBuilder() {}

    public static GitLabSettingsUpdateElasticsearchBuilder builder() {
        return new GitLabSettingsUpdateElasticsearchBuilder();
    }

    public static GitLabSettingsUpdateElasticsearchBuilder builder(final GitLabSettingsUpdateElasticsearch from) {
        return new GitLabSettingsUpdateElasticsearchBuilder()
                .elasticsearchAws(from.elasticsearchAws())
                .elasticsearchAwsAccessKey(from.elasticsearchAwsAccessKey())
                .elasticsearchAwsRegion(from.elasticsearchAwsRegion())
                .elasticsearchAwsSecretAccessKey(from.elasticsearchAwsSecretAccessKey())
                .elasticsearchIndexing(from.elasticsearchIndexing())
                .elasticsearchSearch(from.elasticsearchSearch())
                .elasticsearchPauseIndexing(from.elasticsearchPauseIndexing())
                .elasticsearchAdvancedSearchPauseIndexing(from.elasticsearchAdvancedSearchPauseIndexing())
                .elasticsearchUrl(from.elasticsearchUrl())
                .elasticsearchUsername(from.elasticsearchUsername())
                .elasticsearchPassword(from.elasticsearchPassword())
                .elasticsearchLimitIndexing(from.elasticsearchLimitIndexing())
                .elasticsearchNamespaceIds(from.elasticsearchNamespaceIds())
                .elasticsearchProjectIds(from.elasticsearchProjectIds())
                .elasticsearchClientAdapter(from.elasticsearchClientAdapter())
                .elasticsearchIndexedFieldLengthLimit(from.elasticsearchIndexedFieldLengthLimit())
                .elasticsearchIndexedFileSizeLimitKb(from.elasticsearchIndexedFileSizeLimitKb())
                .elasticsearchMaxBulkConcurrency(from.elasticsearchMaxBulkConcurrency())
                .elasticsearchMaxBulkSizeMb(from.elasticsearchMaxBulkSizeMb())
                .elasticsearchMaxCodeIndexingConcurrency(from.elasticsearchMaxCodeIndexingConcurrency())
                .elasticsearchReplicas(from.elasticsearchReplicas())
                .elasticsearchRequeueWorkers(from.elasticsearchRequeueWorkers())
                .elasticsearchRetryOnFailure(from.elasticsearchRetryOnFailure())
                .elasticsearchShards(from.elasticsearchShards())
                .elasticsearchWorkerNumberOfShards(from.elasticsearchWorkerNumberOfShards())
                .elasticsearchAwsRoleArn(from.elasticsearchAwsRoleArn())
                .elasticsearchClientRequestTimeout(from.elasticsearchClientRequestTimeout())
                .elasticsearchIndexingTimeoutMinutes(from.elasticsearchIndexingTimeoutMinutes())
                .elasticsearchAnalyzersSmartcnEnabled(from.elasticsearchAnalyzersSmartcnEnabled())
                .elasticsearchAnalyzersSmartcnSearch(from.elasticsearchAnalyzersSmartcnSearch())
                .elasticsearchAnalyzersKuromojiEnabled(from.elasticsearchAnalyzersKuromojiEnabled())
                .elasticsearchAnalyzersKuromojiSearch(from.elasticsearchAnalyzersKuromojiSearch())
                .elasticsearchCodeScope(from.elasticsearchCodeScope());
    }

    public GitLabSettingsUpdateElasticsearchBuilder elasticsearchAws(final Boolean elasticsearchAws) {
        this.elasticsearchAws = elasticsearchAws;
        return this;
    }

    public GitLabSettingsUpdateElasticsearchBuilder elasticsearchAwsAccessKey(final String elasticsearchAwsAccessKey) {
        this.elasticsearchAwsAccessKey = elasticsearchAwsAccessKey;
        return this;
    }

    public GitLabSettingsUpdateElasticsearchBuilder elasticsearchAwsRegion(final String elasticsearchAwsRegion) {
        this.elasticsearchAwsRegion = elasticsearchAwsRegion;
        return this;
    }

    public GitLabSettingsUpdateElasticsearchBuilder elasticsearchAwsSecretAccessKey(final String elasticsearchAwsSecretAccessKey) {
        this.elasticsearchAwsSecretAccessKey = elasticsearchAwsSecretAccessKey;
        return this;
    }

    public GitLabSettingsUpdateElasticsearchBuilder elasticsearchIndexing(final Boolean elasticsearchIndexing) {
        this.elasticsearchIndexing = elasticsearchIndexing;
        return this;
    }

    public GitLabSettingsUpdateElasticsearchBuilder elasticsearchSearch(final Boolean elasticsearchSearch) {
        this.elasticsearchSearch = elasticsearchSearch;
        return this;
    }

    public GitLabSettingsUpdateElasticsearchBuilder elasticsearchPauseIndexing(final Boolean elasticsearchPauseIndexing) {
        this.elasticsearchPauseIndexing = elasticsearchPauseIndexing;
        return this;
    }

    public GitLabSettingsUpdateElasticsearchBuilder elasticsearchAdvancedSearchPauseIndexing(final Boolean elasticsearchAdvancedSearchPauseIndexing) {
        this.elasticsearchAdvancedSearchPauseIndexing = elasticsearchAdvancedSearchPauseIndexing;
        return this;
    }

    public GitLabSettingsUpdateElasticsearchBuilder elasticsearchUrl(final String elasticsearchUrl) {
        this.elasticsearchUrl = elasticsearchUrl;
        return this;
    }

    public GitLabSettingsUpdateElasticsearchBuilder elasticsearchUsername(final String elasticsearchUsername) {
        this.elasticsearchUsername = elasticsearchUsername;
        return this;
    }

    public GitLabSettingsUpdateElasticsearchBuilder elasticsearchPassword(final String elasticsearchPassword) {
        this.elasticsearchPassword = elasticsearchPassword;
        return this;
    }

    public GitLabSettingsUpdateElasticsearchBuilder elasticsearchLimitIndexing(final Boolean elasticsearchLimitIndexing) {
        this.elasticsearchLimitIndexing = elasticsearchLimitIndexing;
        return this;
    }

    public GitLabSettingsUpdateElasticsearchBuilder elasticsearchNamespaceIds(final List<Long> elasticsearchNamespaceIds) {
        this.elasticsearchNamespaceIds = elasticsearchNamespaceIds;
        return this;
    }

    public GitLabSettingsUpdateElasticsearchBuilder elasticsearchProjectIds(final List<Long> elasticsearchProjectIds) {
        this.elasticsearchProjectIds = elasticsearchProjectIds;
        return this;
    }

    public GitLabSettingsUpdateElasticsearchBuilder elasticsearchClientAdapter(final String elasticsearchClientAdapter) {
        this.elasticsearchClientAdapter = elasticsearchClientAdapter;
        return this;
    }

    public GitLabSettingsUpdateElasticsearchBuilder elasticsearchIndexedFieldLengthLimit(final Integer elasticsearchIndexedFieldLengthLimit) {
        this.elasticsearchIndexedFieldLengthLimit = elasticsearchIndexedFieldLengthLimit;
        return this;
    }

    public GitLabSettingsUpdateElasticsearchBuilder elasticsearchIndexedFileSizeLimitKb(final Integer elasticsearchIndexedFileSizeLimitKb) {
        this.elasticsearchIndexedFileSizeLimitKb = elasticsearchIndexedFileSizeLimitKb;
        return this;
    }

    public GitLabSettingsUpdateElasticsearchBuilder elasticsearchMaxBulkConcurrency(final Integer elasticsearchMaxBulkConcurrency) {
        this.elasticsearchMaxBulkConcurrency = elasticsearchMaxBulkConcurrency;
        return this;
    }

    public GitLabSettingsUpdateElasticsearchBuilder elasticsearchMaxBulkSizeMb(final Integer elasticsearchMaxBulkSizeMb) {
        this.elasticsearchMaxBulkSizeMb = elasticsearchMaxBulkSizeMb;
        return this;
    }

    public GitLabSettingsUpdateElasticsearchBuilder elasticsearchMaxCodeIndexingConcurrency(final Integer elasticsearchMaxCodeIndexingConcurrency) {
        this.elasticsearchMaxCodeIndexingConcurrency = elasticsearchMaxCodeIndexingConcurrency;
        return this;
    }

    public GitLabSettingsUpdateElasticsearchBuilder elasticsearchReplicas(final GitLabSettingsUpdateElasticsearchReplicas elasticsearchReplicas) {
        this.elasticsearchReplicas = elasticsearchReplicas;
        return this;
    }

    public GitLabSettingsUpdateElasticsearchBuilder elasticsearchRequeueWorkers(final Boolean elasticsearchRequeueWorkers) {
        this.elasticsearchRequeueWorkers = elasticsearchRequeueWorkers;
        return this;
    }

    public GitLabSettingsUpdateElasticsearchBuilder elasticsearchRetryOnFailure(final Integer elasticsearchRetryOnFailure) {
        this.elasticsearchRetryOnFailure = elasticsearchRetryOnFailure;
        return this;
    }

    public GitLabSettingsUpdateElasticsearchBuilder elasticsearchShards(final GitLabSettingsUpdateElasticsearchShards elasticsearchShards) {
        this.elasticsearchShards = elasticsearchShards;
        return this;
    }

    public GitLabSettingsUpdateElasticsearchBuilder elasticsearchWorkerNumberOfShards(final Integer elasticsearchWorkerNumberOfShards) {
        this.elasticsearchWorkerNumberOfShards = elasticsearchWorkerNumberOfShards;
        return this;
    }

    public GitLabSettingsUpdateElasticsearchBuilder elasticsearchAwsRoleArn(final String elasticsearchAwsRoleArn) {
        this.elasticsearchAwsRoleArn = elasticsearchAwsRoleArn;
        return this;
    }

    public GitLabSettingsUpdateElasticsearchBuilder elasticsearchClientRequestTimeout(final String elasticsearchClientRequestTimeout) {
        this.elasticsearchClientRequestTimeout = elasticsearchClientRequestTimeout;
        return this;
    }

    public GitLabSettingsUpdateElasticsearchBuilder elasticsearchIndexingTimeoutMinutes(final String elasticsearchIndexingTimeoutMinutes) {
        this.elasticsearchIndexingTimeoutMinutes = elasticsearchIndexingTimeoutMinutes;
        return this;
    }

    public GitLabSettingsUpdateElasticsearchBuilder elasticsearchAnalyzersSmartcnEnabled(final String elasticsearchAnalyzersSmartcnEnabled) {
        this.elasticsearchAnalyzersSmartcnEnabled = elasticsearchAnalyzersSmartcnEnabled;
        return this;
    }

    public GitLabSettingsUpdateElasticsearchBuilder elasticsearchAnalyzersSmartcnSearch(final String elasticsearchAnalyzersSmartcnSearch) {
        this.elasticsearchAnalyzersSmartcnSearch = elasticsearchAnalyzersSmartcnSearch;
        return this;
    }

    public GitLabSettingsUpdateElasticsearchBuilder elasticsearchAnalyzersKuromojiEnabled(final String elasticsearchAnalyzersKuromojiEnabled) {
        this.elasticsearchAnalyzersKuromojiEnabled = elasticsearchAnalyzersKuromojiEnabled;
        return this;
    }

    public GitLabSettingsUpdateElasticsearchBuilder elasticsearchAnalyzersKuromojiSearch(final String elasticsearchAnalyzersKuromojiSearch) {
        this.elasticsearchAnalyzersKuromojiSearch = elasticsearchAnalyzersKuromojiSearch;
        return this;
    }

    public GitLabSettingsUpdateElasticsearchBuilder elasticsearchCodeScope(final String elasticsearchCodeScope) {
        this.elasticsearchCodeScope = elasticsearchCodeScope;
        return this;
    }

    public GitLabSettingsUpdateElasticsearch build() {
        return new GitLabSettingsUpdateElasticsearch(elasticsearchAws, elasticsearchAwsAccessKey, elasticsearchAwsRegion, elasticsearchAwsSecretAccessKey, elasticsearchIndexing, elasticsearchSearch, elasticsearchPauseIndexing, elasticsearchAdvancedSearchPauseIndexing, elasticsearchUrl, elasticsearchUsername, elasticsearchPassword, elasticsearchLimitIndexing, elasticsearchNamespaceIds, elasticsearchProjectIds, elasticsearchClientAdapter, elasticsearchIndexedFieldLengthLimit, elasticsearchIndexedFileSizeLimitKb, elasticsearchMaxBulkConcurrency, elasticsearchMaxBulkSizeMb, elasticsearchMaxCodeIndexingConcurrency, elasticsearchReplicas, elasticsearchRequeueWorkers, elasticsearchRetryOnFailure, elasticsearchShards, elasticsearchWorkerNumberOfShards, elasticsearchAwsRoleArn, elasticsearchClientRequestTimeout, elasticsearchIndexingTimeoutMinutes, elasticsearchAnalyzersSmartcnEnabled, elasticsearchAnalyzersSmartcnSearch, elasticsearchAnalyzersKuromojiEnabled, elasticsearchAnalyzersKuromojiSearch, elasticsearchCodeScope);
    }
}
