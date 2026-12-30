package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabApplicationSettingProject(
        @Nullable String projectExportEnabled,
        @Nullable String projectCreateLimit,
        @Nullable String projectImportLimit,
        @Nullable String projectExportLimit,
        @Nullable String projectExportLimitPerRootNamespace,
        @Nullable String projectDownloadExportLimit,
        @Nullable String projectRelationsExportLimit,
        @Nullable String projectRelationsExportDownloadLimit,
        @Nullable String projectRunnerTokenExpirationInterval,
        @Nullable String projectApiLimit,
        @Nullable String projectInvitedGroupsApiLimit,
        @Nullable String projectRepositoriesArchiveLimit,
        @Nullable String projectRepositoriesArchiveUnauthenticatedLimit,
        @Nullable String projectRepositoriesBlameLimit,
        @Nullable String projectRepositoriesBlameUnauthenticatedLimit,
        @Nullable String projectRepositoriesBlobsBatchLimit,
        @Nullable String projectRepositoryCommitsApiLimit,
        @Nullable String projectRepositoriesCompareLimit,
        @Nullable String projectRepositoriesCompareUnauthenticatedLimit,
        @Nullable String projectMembersApiLimit,
        @Nullable String projectHooksCreateLimit,
        @Nullable String projectJobsApiRateLimit,
        @Nullable String projectSecretsLimit,
        @Nullable String projectAuditEventsApiLimit,
        @Nullable String projectValueStreamAnalyticsLimit,
        @Nullable String projectTopicsRequireAuthentication) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code projectRunnerTokenExpirationInterval}, {@code projectSecretsLimit} redacted
     */
    @Override
    public String toString() {
        return "GitLabApplicationSettingProject[projectExportEnabled=" + projectExportEnabled + ", projectCreateLimit="
                + projectCreateLimit + ", projectImportLimit=" + projectImportLimit + ", projectExportLimit="
                + projectExportLimit + ", projectExportLimitPerRootNamespace=" + projectExportLimitPerRootNamespace
                + ", projectDownloadExportLimit=" + projectDownloadExportLimit + ", projectRelationsExportLimit="
                + projectRelationsExportLimit + ", projectRelationsExportDownloadLimit="
                + projectRelationsExportDownloadLimit
                + ", projectRunnerTokenExpirationInterval=<redacted>, projectApiLimit=" + projectApiLimit
                + ", projectInvitedGroupsApiLimit=" + projectInvitedGroupsApiLimit
                + ", projectRepositoriesArchiveLimit=" + projectRepositoriesArchiveLimit
                + ", projectRepositoriesArchiveUnauthenticatedLimit=" + projectRepositoriesArchiveUnauthenticatedLimit
                + ", projectRepositoriesBlameLimit=" + projectRepositoriesBlameLimit
                + ", projectRepositoriesBlameUnauthenticatedLimit=" + projectRepositoriesBlameUnauthenticatedLimit
                + ", projectRepositoriesBlobsBatchLimit=" + projectRepositoriesBlobsBatchLimit
                + ", projectRepositoryCommitsApiLimit=" + projectRepositoryCommitsApiLimit
                + ", projectRepositoriesCompareLimit=" + projectRepositoriesCompareLimit
                + ", projectRepositoriesCompareUnauthenticatedLimit=" + projectRepositoriesCompareUnauthenticatedLimit
                + ", projectMembersApiLimit=" + projectMembersApiLimit + ", projectHooksCreateLimit="
                + projectHooksCreateLimit + ", projectJobsApiRateLimit=" + projectJobsApiRateLimit
                + ", projectSecretsLimit=<redacted>, projectAuditEventsApiLimit=" + projectAuditEventsApiLimit
                + ", projectValueStreamAnalyticsLimit=" + projectValueStreamAnalyticsLimit
                + ", projectTopicsRequireAuthentication=" + projectTopicsRequireAuthentication + "]";
    }
}
