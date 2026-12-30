package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSettingsUpdateProjectBuilder {

    private Boolean projectExportEnabled;
    private Integer projectRunnerTokenExpirationInterval;
    private Integer projectExportLimitPerRootNamespace;
    private Integer projectRelationsExportLimit;
    private Integer projectRelationsExportDownloadLimit;
    private Integer projectJobsApiRateLimit;
    private Integer projectApiLimit;
    private Integer projectCreateLimit;
    private Integer projectHooksCreateLimit;
    private Integer projectDownloadExportLimit;
    private Integer projectExportLimit;
    private Integer projectImportLimit;
    private Integer projectInvitedGroupsApiLimit;
    private Integer projectMembersApiLimit;
    private Integer projectRepositoriesBlameLimit;
    private Integer projectRepositoriesBlameUnauthenticatedLimit;
    private Integer projectRepositoriesBlobsBatchLimit;
    private Integer projectAuditEventsApiLimit;
    private Integer projectSecretsLimit;
    private String projectRepositoriesArchiveLimit;
    private String projectRepositoriesArchiveUnauthenticatedLimit;
    private String projectRepositoryCommitsApiLimit;
    private String projectRepositoriesCompareLimit;
    private String projectRepositoriesCompareUnauthenticatedLimit;
    private Integer projectValueStreamAnalyticsLimit;
    private Boolean projectTopicsRequireAuthentication;

    private GitLabSettingsUpdateProjectBuilder() {}

    public static GitLabSettingsUpdateProjectBuilder builder() {
        return new GitLabSettingsUpdateProjectBuilder();
    }

    public static GitLabSettingsUpdateProjectBuilder builder(final GitLabSettingsUpdateProject from) {
        return new GitLabSettingsUpdateProjectBuilder()
                .projectExportEnabled(from.projectExportEnabled())
                .projectRunnerTokenExpirationInterval(from.projectRunnerTokenExpirationInterval())
                .projectExportLimitPerRootNamespace(from.projectExportLimitPerRootNamespace())
                .projectRelationsExportLimit(from.projectRelationsExportLimit())
                .projectRelationsExportDownloadLimit(from.projectRelationsExportDownloadLimit())
                .projectJobsApiRateLimit(from.projectJobsApiRateLimit())
                .projectApiLimit(from.projectApiLimit())
                .projectCreateLimit(from.projectCreateLimit())
                .projectHooksCreateLimit(from.projectHooksCreateLimit())
                .projectDownloadExportLimit(from.projectDownloadExportLimit())
                .projectExportLimit(from.projectExportLimit())
                .projectImportLimit(from.projectImportLimit())
                .projectInvitedGroupsApiLimit(from.projectInvitedGroupsApiLimit())
                .projectMembersApiLimit(from.projectMembersApiLimit())
                .projectRepositoriesBlameLimit(from.projectRepositoriesBlameLimit())
                .projectRepositoriesBlameUnauthenticatedLimit(from.projectRepositoriesBlameUnauthenticatedLimit())
                .projectRepositoriesBlobsBatchLimit(from.projectRepositoriesBlobsBatchLimit())
                .projectAuditEventsApiLimit(from.projectAuditEventsApiLimit())
                .projectSecretsLimit(from.projectSecretsLimit())
                .projectRepositoriesArchiveLimit(from.projectRepositoriesArchiveLimit())
                .projectRepositoriesArchiveUnauthenticatedLimit(from.projectRepositoriesArchiveUnauthenticatedLimit())
                .projectRepositoryCommitsApiLimit(from.projectRepositoryCommitsApiLimit())
                .projectRepositoriesCompareLimit(from.projectRepositoriesCompareLimit())
                .projectRepositoriesCompareUnauthenticatedLimit(from.projectRepositoriesCompareUnauthenticatedLimit())
                .projectValueStreamAnalyticsLimit(from.projectValueStreamAnalyticsLimit())
                .projectTopicsRequireAuthentication(from.projectTopicsRequireAuthentication());
    }

    public GitLabSettingsUpdateProjectBuilder projectExportEnabled(final Boolean projectExportEnabled) {
        this.projectExportEnabled = projectExportEnabled;
        return this;
    }

    public GitLabSettingsUpdateProjectBuilder projectRunnerTokenExpirationInterval(final Integer projectRunnerTokenExpirationInterval) {
        this.projectRunnerTokenExpirationInterval = projectRunnerTokenExpirationInterval;
        return this;
    }

    public GitLabSettingsUpdateProjectBuilder projectExportLimitPerRootNamespace(final Integer projectExportLimitPerRootNamespace) {
        this.projectExportLimitPerRootNamespace = projectExportLimitPerRootNamespace;
        return this;
    }

    public GitLabSettingsUpdateProjectBuilder projectRelationsExportLimit(final Integer projectRelationsExportLimit) {
        this.projectRelationsExportLimit = projectRelationsExportLimit;
        return this;
    }

    public GitLabSettingsUpdateProjectBuilder projectRelationsExportDownloadLimit(final Integer projectRelationsExportDownloadLimit) {
        this.projectRelationsExportDownloadLimit = projectRelationsExportDownloadLimit;
        return this;
    }

    public GitLabSettingsUpdateProjectBuilder projectJobsApiRateLimit(final Integer projectJobsApiRateLimit) {
        this.projectJobsApiRateLimit = projectJobsApiRateLimit;
        return this;
    }

    public GitLabSettingsUpdateProjectBuilder projectApiLimit(final Integer projectApiLimit) {
        this.projectApiLimit = projectApiLimit;
        return this;
    }

    public GitLabSettingsUpdateProjectBuilder projectCreateLimit(final Integer projectCreateLimit) {
        this.projectCreateLimit = projectCreateLimit;
        return this;
    }

    public GitLabSettingsUpdateProjectBuilder projectHooksCreateLimit(final Integer projectHooksCreateLimit) {
        this.projectHooksCreateLimit = projectHooksCreateLimit;
        return this;
    }

    public GitLabSettingsUpdateProjectBuilder projectDownloadExportLimit(final Integer projectDownloadExportLimit) {
        this.projectDownloadExportLimit = projectDownloadExportLimit;
        return this;
    }

    public GitLabSettingsUpdateProjectBuilder projectExportLimit(final Integer projectExportLimit) {
        this.projectExportLimit = projectExportLimit;
        return this;
    }

    public GitLabSettingsUpdateProjectBuilder projectImportLimit(final Integer projectImportLimit) {
        this.projectImportLimit = projectImportLimit;
        return this;
    }

    public GitLabSettingsUpdateProjectBuilder projectInvitedGroupsApiLimit(final Integer projectInvitedGroupsApiLimit) {
        this.projectInvitedGroupsApiLimit = projectInvitedGroupsApiLimit;
        return this;
    }

    public GitLabSettingsUpdateProjectBuilder projectMembersApiLimit(final Integer projectMembersApiLimit) {
        this.projectMembersApiLimit = projectMembersApiLimit;
        return this;
    }

    public GitLabSettingsUpdateProjectBuilder projectRepositoriesBlameLimit(final Integer projectRepositoriesBlameLimit) {
        this.projectRepositoriesBlameLimit = projectRepositoriesBlameLimit;
        return this;
    }

    public GitLabSettingsUpdateProjectBuilder projectRepositoriesBlameUnauthenticatedLimit(final Integer projectRepositoriesBlameUnauthenticatedLimit) {
        this.projectRepositoriesBlameUnauthenticatedLimit = projectRepositoriesBlameUnauthenticatedLimit;
        return this;
    }

    public GitLabSettingsUpdateProjectBuilder projectRepositoriesBlobsBatchLimit(final Integer projectRepositoriesBlobsBatchLimit) {
        this.projectRepositoriesBlobsBatchLimit = projectRepositoriesBlobsBatchLimit;
        return this;
    }

    public GitLabSettingsUpdateProjectBuilder projectAuditEventsApiLimit(final Integer projectAuditEventsApiLimit) {
        this.projectAuditEventsApiLimit = projectAuditEventsApiLimit;
        return this;
    }

    public GitLabSettingsUpdateProjectBuilder projectSecretsLimit(final Integer projectSecretsLimit) {
        this.projectSecretsLimit = projectSecretsLimit;
        return this;
    }

    public GitLabSettingsUpdateProjectBuilder projectRepositoriesArchiveLimit(final String projectRepositoriesArchiveLimit) {
        this.projectRepositoriesArchiveLimit = projectRepositoriesArchiveLimit;
        return this;
    }

    public GitLabSettingsUpdateProjectBuilder projectRepositoriesArchiveUnauthenticatedLimit(final String projectRepositoriesArchiveUnauthenticatedLimit) {
        this.projectRepositoriesArchiveUnauthenticatedLimit = projectRepositoriesArchiveUnauthenticatedLimit;
        return this;
    }

    public GitLabSettingsUpdateProjectBuilder projectRepositoryCommitsApiLimit(final String projectRepositoryCommitsApiLimit) {
        this.projectRepositoryCommitsApiLimit = projectRepositoryCommitsApiLimit;
        return this;
    }

    public GitLabSettingsUpdateProjectBuilder projectRepositoriesCompareLimit(final String projectRepositoriesCompareLimit) {
        this.projectRepositoriesCompareLimit = projectRepositoriesCompareLimit;
        return this;
    }

    public GitLabSettingsUpdateProjectBuilder projectRepositoriesCompareUnauthenticatedLimit(final String projectRepositoriesCompareUnauthenticatedLimit) {
        this.projectRepositoriesCompareUnauthenticatedLimit = projectRepositoriesCompareUnauthenticatedLimit;
        return this;
    }

    public GitLabSettingsUpdateProjectBuilder projectValueStreamAnalyticsLimit(final Integer projectValueStreamAnalyticsLimit) {
        this.projectValueStreamAnalyticsLimit = projectValueStreamAnalyticsLimit;
        return this;
    }

    public GitLabSettingsUpdateProjectBuilder projectTopicsRequireAuthentication(final Boolean projectTopicsRequireAuthentication) {
        this.projectTopicsRequireAuthentication = projectTopicsRequireAuthentication;
        return this;
    }

    public GitLabSettingsUpdateProject build() {
        return new GitLabSettingsUpdateProject(projectExportEnabled, projectRunnerTokenExpirationInterval, projectExportLimitPerRootNamespace, projectRelationsExportLimit, projectRelationsExportDownloadLimit, projectJobsApiRateLimit, projectApiLimit, projectCreateLimit, projectHooksCreateLimit, projectDownloadExportLimit, projectExportLimit, projectImportLimit, projectInvitedGroupsApiLimit, projectMembersApiLimit, projectRepositoriesBlameLimit, projectRepositoriesBlameUnauthenticatedLimit, projectRepositoriesBlobsBatchLimit, projectAuditEventsApiLimit, projectSecretsLimit, projectRepositoriesArchiveLimit, projectRepositoriesArchiveUnauthenticatedLimit, projectRepositoryCommitsApiLimit, projectRepositoriesCompareLimit, projectRepositoriesCompareUnauthenticatedLimit, projectValueStreamAnalyticsLimit, projectTopicsRequireAuthentication);
    }
}
