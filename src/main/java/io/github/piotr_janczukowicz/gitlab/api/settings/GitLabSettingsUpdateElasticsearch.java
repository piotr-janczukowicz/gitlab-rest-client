package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSettingsUpdateElasticsearch(
        @Nullable Boolean elasticsearchAws,
        @Nullable String elasticsearchAwsAccessKey,
        @Nullable String elasticsearchAwsRegion,
        @Nullable String elasticsearchAwsSecretAccessKey,
        @Nullable Boolean elasticsearchIndexing,
        @Nullable Boolean elasticsearchSearch,
        @Nullable Boolean elasticsearchPauseIndexing,
        @Nullable Boolean elasticsearchAdvancedSearchPauseIndexing,
        @Nullable String elasticsearchUrl,
        @Nullable String elasticsearchUsername,
        @Nullable String elasticsearchPassword,
        @Nullable Boolean elasticsearchLimitIndexing,
        @Nullable List<Long> elasticsearchNamespaceIds,
        @Nullable List<Long> elasticsearchProjectIds,
        @Nullable String elasticsearchClientAdapter,
        @Nullable Integer elasticsearchIndexedFieldLengthLimit,
        @Nullable Integer elasticsearchIndexedFileSizeLimitKb,
        @Nullable Integer elasticsearchMaxBulkConcurrency,
        @Nullable Integer elasticsearchMaxBulkSizeMb,
        @Nullable Integer elasticsearchMaxCodeIndexingConcurrency,
        @Nullable GitLabSettingsUpdateElasticsearchReplicas elasticsearchReplicas,
        @Nullable Boolean elasticsearchRequeueWorkers,
        @Nullable Integer elasticsearchRetryOnFailure,
        @Nullable GitLabSettingsUpdateElasticsearchShards elasticsearchShards,
        @Nullable Integer elasticsearchWorkerNumberOfShards,
        @Nullable String elasticsearchAwsRoleArn,
        @Nullable String elasticsearchClientRequestTimeout,
        @Nullable String elasticsearchIndexingTimeoutMinutes,
        @Nullable String elasticsearchAnalyzersSmartcnEnabled,
        @Nullable String elasticsearchAnalyzersSmartcnSearch,
        @Nullable String elasticsearchAnalyzersKuromojiEnabled,
        @Nullable String elasticsearchAnalyzersKuromojiSearch,
        @Nullable String elasticsearchCodeScope) {
    public GitLabSettingsUpdateElasticsearch {
        elasticsearchNamespaceIds = ListUtils.copy(elasticsearchNamespaceIds);
        elasticsearchProjectIds = ListUtils.copy(elasticsearchProjectIds);
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code elasticsearchAwsSecretAccessKey}, {@code elasticsearchPassword} redacted
     */
    @Override
    public String toString() {
        return "GitLabSettingsUpdateElasticsearch[elasticsearchAws=" + elasticsearchAws + ", elasticsearchAwsAccessKey="
                + elasticsearchAwsAccessKey + ", elasticsearchAwsRegion=" + elasticsearchAwsRegion
                + ", elasticsearchAwsSecretAccessKey=<redacted>, elasticsearchIndexing=" + elasticsearchIndexing
                + ", elasticsearchSearch=" + elasticsearchSearch + ", elasticsearchPauseIndexing="
                + elasticsearchPauseIndexing + ", elasticsearchAdvancedSearchPauseIndexing="
                + elasticsearchAdvancedSearchPauseIndexing + ", elasticsearchUrl=" + elasticsearchUrl
                + ", elasticsearchUsername=" + elasticsearchUsername
                + ", elasticsearchPassword=<redacted>, elasticsearchLimitIndexing=" + elasticsearchLimitIndexing
                + ", elasticsearchNamespaceIds=" + elasticsearchNamespaceIds + ", elasticsearchProjectIds="
                + elasticsearchProjectIds + ", elasticsearchClientAdapter=" + elasticsearchClientAdapter
                + ", elasticsearchIndexedFieldLengthLimit=" + elasticsearchIndexedFieldLengthLimit
                + ", elasticsearchIndexedFileSizeLimitKb=" + elasticsearchIndexedFileSizeLimitKb
                + ", elasticsearchMaxBulkConcurrency=" + elasticsearchMaxBulkConcurrency
                + ", elasticsearchMaxBulkSizeMb=" + elasticsearchMaxBulkSizeMb
                + ", elasticsearchMaxCodeIndexingConcurrency=" + elasticsearchMaxCodeIndexingConcurrency
                + ", elasticsearchReplicas=" + elasticsearchReplicas + ", elasticsearchRequeueWorkers="
                + elasticsearchRequeueWorkers + ", elasticsearchRetryOnFailure=" + elasticsearchRetryOnFailure
                + ", elasticsearchShards=" + elasticsearchShards + ", elasticsearchWorkerNumberOfShards="
                + elasticsearchWorkerNumberOfShards + ", elasticsearchAwsRoleArn=" + elasticsearchAwsRoleArn
                + ", elasticsearchClientRequestTimeout=" + elasticsearchClientRequestTimeout
                + ", elasticsearchIndexingTimeoutMinutes=" + elasticsearchIndexingTimeoutMinutes
                + ", elasticsearchAnalyzersSmartcnEnabled=" + elasticsearchAnalyzersSmartcnEnabled
                + ", elasticsearchAnalyzersSmartcnSearch=" + elasticsearchAnalyzersSmartcnSearch
                + ", elasticsearchAnalyzersKuromojiEnabled=" + elasticsearchAnalyzersKuromojiEnabled
                + ", elasticsearchAnalyzersKuromojiSearch=" + elasticsearchAnalyzersKuromojiSearch
                + ", elasticsearchCodeScope=" + elasticsearchCodeScope + "]";
    }
}
