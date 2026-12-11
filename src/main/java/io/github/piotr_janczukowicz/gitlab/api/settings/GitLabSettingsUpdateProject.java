package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSettingsUpdateProject(
        @Nullable Boolean projectExportEnabled,
        @Nullable Integer projectRunnerTokenExpirationInterval,
        @Nullable Integer projectExportLimitPerRootNamespace,
        @Nullable Integer projectRelationsExportLimit,
        @Nullable Integer projectRelationsExportDownloadLimit,
        @Nullable Integer projectJobsApiRateLimit,
        @Nullable String projectApiLimit,
        @Nullable String projectCreateLimit,
        @Nullable String projectHooksCreateLimit,
        @Nullable String projectDownloadExportLimit,
        @Nullable String projectExportLimit,
        @Nullable String projectImportLimit,
        @Nullable String projectInvitedGroupsApiLimit,
        @Nullable String projectMembersApiLimit,
        @Nullable String projectRepositoriesBlameLimit,
        @Nullable String projectRepositoriesBlameUnauthenticatedLimit,
        @Nullable String projectRepositoriesBlobsBatchLimit,
        @Nullable Integer projectAuditEventsApiLimit,
        @Nullable String projectSecretsLimit,
        @Nullable String projectRepositoriesArchiveLimit,
        @Nullable String projectRepositoriesArchiveUnauthenticatedLimit,
        @Nullable String projectRepositoryCommitsApiLimit,
        @Nullable String projectRepositoriesCompareLimit,
        @Nullable String projectRepositoriesCompareUnauthenticatedLimit,
        @Nullable Integer projectValueStreamAnalyticsLimit) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code projectSecretsLimit} redacted
     */
    @Override
    public String toString() {
        return "GitLabSettingsUpdateProject[projectExportEnabled=" + projectExportEnabled
                + ", projectRunnerTokenExpirationInterval=" + projectRunnerTokenExpirationInterval
                + ", projectExportLimitPerRootNamespace=" + projectExportLimitPerRootNamespace
                + ", projectRelationsExportLimit=" + projectRelationsExportLimit
                + ", projectRelationsExportDownloadLimit=" + projectRelationsExportDownloadLimit
                + ", projectJobsApiRateLimit=" + projectJobsApiRateLimit + ", projectApiLimit=" + projectApiLimit
                + ", projectCreateLimit=" + projectCreateLimit + ", projectHooksCreateLimit=" + projectHooksCreateLimit
                + ", projectDownloadExportLimit=" + projectDownloadExportLimit + ", projectExportLimit="
                + projectExportLimit + ", projectImportLimit=" + projectImportLimit + ", projectInvitedGroupsApiLimit="
                + projectInvitedGroupsApiLimit + ", projectMembersApiLimit=" + projectMembersApiLimit
                + ", projectRepositoriesBlameLimit=" + projectRepositoriesBlameLimit
                + ", projectRepositoriesBlameUnauthenticatedLimit=" + projectRepositoriesBlameUnauthenticatedLimit
                + ", projectRepositoriesBlobsBatchLimit=" + projectRepositoriesBlobsBatchLimit
                + ", projectAuditEventsApiLimit=" + projectAuditEventsApiLimit
                + ", projectSecretsLimit=<redacted>, projectRepositoriesArchiveLimit=" + projectRepositoriesArchiveLimit
                + ", projectRepositoriesArchiveUnauthenticatedLimit=" + projectRepositoriesArchiveUnauthenticatedLimit
                + ", projectRepositoryCommitsApiLimit=" + projectRepositoryCommitsApiLimit
                + ", projectRepositoriesCompareLimit=" + projectRepositoriesCompareLimit
                + ", projectRepositoriesCompareUnauthenticatedLimit=" + projectRepositoriesCompareUnauthenticatedLimit
                + ", projectValueStreamAnalyticsLimit=" + projectValueStreamAnalyticsLimit + "]";
    }
}
