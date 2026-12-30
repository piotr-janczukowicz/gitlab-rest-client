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
        @Nullable Integer projectApiLimit,
        @Nullable Integer projectCreateLimit,
        @Nullable Integer projectHooksCreateLimit,
        @Nullable Integer projectDownloadExportLimit,
        @Nullable Integer projectExportLimit,
        @Nullable Integer projectImportLimit,
        @Nullable Integer projectInvitedGroupsApiLimit,
        @Nullable Integer projectMembersApiLimit,
        @Nullable Integer projectRepositoriesBlameLimit,
        @Nullable Integer projectRepositoriesBlameUnauthenticatedLimit,
        @Nullable Integer projectRepositoriesBlobsBatchLimit,
        @Nullable Integer projectAuditEventsApiLimit,
        @Nullable Integer projectSecretsLimit,
        @Nullable String projectRepositoriesArchiveLimit,
        @Nullable String projectRepositoriesArchiveUnauthenticatedLimit,
        @Nullable String projectRepositoryCommitsApiLimit,
        @Nullable String projectRepositoriesCompareLimit,
        @Nullable String projectRepositoriesCompareUnauthenticatedLimit,
        @Nullable Integer projectValueStreamAnalyticsLimit,
        @Nullable Boolean projectTopicsRequireAuthentication) {}
