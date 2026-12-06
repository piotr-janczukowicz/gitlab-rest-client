package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabApplicationSettingElasticsearch(
        @Nullable String elasticsearchAwsAccessKey,
        @Nullable String elasticsearchAwsRegion,
        @Nullable String elasticsearchAwsRoleArn,
        @Nullable String elasticsearchAwsSecretAccessKey,
        @Nullable String elasticsearchAws,
        @Nullable String elasticsearchClientAdapter,
        @Nullable String elasticsearchClientRequestTimeout,
        @Nullable String elasticsearchIndexedFieldLengthLimit,
        @Nullable String elasticsearchIndexedFileSizeLimitKb,
        @Nullable String elasticsearchIndexingTimeoutMinutes,
        @Nullable String elasticsearchIndexing,
        @Nullable String elasticsearchRequeueWorkers,
        @Nullable String elasticsearchLimitIndexing,
        @Nullable String elasticsearchWorkerNumberOfShards,
        @Nullable String elasticsearchMaxBulkConcurrency,
        @Nullable String elasticsearchMaxBulkSizeMb,
        @Nullable String elasticsearchMaxCodeIndexingConcurrency,
        @Nullable List<Long> elasticsearchNamespaceIds,
        @Nullable String elasticsearchPauseIndexing,
        @Nullable String elasticsearchAdvancedSearchPauseIndexing,
        @Nullable List<Long> elasticsearchProjectIds,
        @Nullable String elasticsearchRetryOnFailure,
        @Nullable String elasticsearchReplicas,
        @Nullable String elasticsearchSearch,
        @Nullable String elasticsearchShards,
        @Nullable List<String> elasticsearchUrl,
        @Nullable String elasticsearchUsername,
        @Nullable String elasticsearchPassword,
        @Nullable String elasticsearchAnalyzersSmartcnEnabled,
        @Nullable String elasticsearchAnalyzersSmartcnSearch,
        @Nullable String elasticsearchAnalyzersKuromojiEnabled,
        @Nullable String elasticsearchAnalyzersKuromojiSearch,
        @Nullable String elasticsearchCodeScope,
        @Nullable List<GitLabElasticIndexSetting> elasticsearchIndexSettings) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code elasticsearchAwsSecretAccessKey}, {@code elasticsearchPassword} redacted
     */
    @Override
    public String toString() {
        return "GitLabApplicationSettingElasticsearch[elasticsearchAwsAccessKey=" + elasticsearchAwsAccessKey
                + ", elasticsearchAwsRegion=" + elasticsearchAwsRegion + ", elasticsearchAwsRoleArn="
                + elasticsearchAwsRoleArn + ", elasticsearchAwsSecretAccessKey=<redacted>, elasticsearchAws="
                + elasticsearchAws + ", elasticsearchClientAdapter=" + elasticsearchClientAdapter
                + ", elasticsearchClientRequestTimeout=" + elasticsearchClientRequestTimeout
                + ", elasticsearchIndexedFieldLengthLimit=" + elasticsearchIndexedFieldLengthLimit
                + ", elasticsearchIndexedFileSizeLimitKb=" + elasticsearchIndexedFileSizeLimitKb
                + ", elasticsearchIndexingTimeoutMinutes=" + elasticsearchIndexingTimeoutMinutes
                + ", elasticsearchIndexing=" + elasticsearchIndexing + ", elasticsearchRequeueWorkers="
                + elasticsearchRequeueWorkers + ", elasticsearchLimitIndexing=" + elasticsearchLimitIndexing
                + ", elasticsearchWorkerNumberOfShards=" + elasticsearchWorkerNumberOfShards
                + ", elasticsearchMaxBulkConcurrency=" + elasticsearchMaxBulkConcurrency
                + ", elasticsearchMaxBulkSizeMb=" + elasticsearchMaxBulkSizeMb
                + ", elasticsearchMaxCodeIndexingConcurrency=" + elasticsearchMaxCodeIndexingConcurrency
                + ", elasticsearchNamespaceIds=" + elasticsearchNamespaceIds + ", elasticsearchPauseIndexing="
                + elasticsearchPauseIndexing + ", elasticsearchAdvancedSearchPauseIndexing="
                + elasticsearchAdvancedSearchPauseIndexing + ", elasticsearchProjectIds=" + elasticsearchProjectIds
                + ", elasticsearchRetryOnFailure=" + elasticsearchRetryOnFailure + ", elasticsearchReplicas="
                + elasticsearchReplicas + ", elasticsearchSearch=" + elasticsearchSearch + ", elasticsearchShards="
                + elasticsearchShards + ", elasticsearchUrl=" + elasticsearchUrl + ", elasticsearchUsername="
                + elasticsearchUsername + ", elasticsearchPassword=<redacted>, elasticsearchAnalyzersSmartcnEnabled="
                + elasticsearchAnalyzersSmartcnEnabled + ", elasticsearchAnalyzersSmartcnSearch="
                + elasticsearchAnalyzersSmartcnSearch + ", elasticsearchAnalyzersKuromojiEnabled="
                + elasticsearchAnalyzersKuromojiEnabled + ", elasticsearchAnalyzersKuromojiSearch="
                + elasticsearchAnalyzersKuromojiSearch + ", elasticsearchCodeScope=" + elasticsearchCodeScope
                + ", elasticsearchIndexSettings=" + elasticsearchIndexSettings + "]";
    }
}
