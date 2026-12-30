package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabApplicationSettingProjectBuilder {

    private String projectExportEnabled;
    private String projectCreateLimit;
    private String projectImportLimit;
    private String projectExportLimit;
    private String projectExportLimitPerRootNamespace;
    private String projectDownloadExportLimit;
    private String projectRelationsExportLimit;
    private String projectRelationsExportDownloadLimit;
    private String projectRunnerTokenExpirationInterval;
    private String projectApiLimit;
    private String projectInvitedGroupsApiLimit;
    private String projectRepositoriesArchiveLimit;
    private String projectRepositoriesArchiveUnauthenticatedLimit;
    private String projectRepositoriesBlameLimit;
    private String projectRepositoriesBlameUnauthenticatedLimit;
    private String projectRepositoriesBlobsBatchLimit;
    private String projectRepositoryCommitsApiLimit;
    private String projectRepositoriesCompareLimit;
    private String projectRepositoriesCompareUnauthenticatedLimit;
    private String projectMembersApiLimit;
    private String projectHooksCreateLimit;
    private String projectJobsApiRateLimit;
    private String projectSecretsLimit;
    private String projectAuditEventsApiLimit;
    private String projectValueStreamAnalyticsLimit;
    private String projectTopicsRequireAuthentication;

    private GitLabApplicationSettingProjectBuilder() {}

    public static GitLabApplicationSettingProjectBuilder builder() {
        return new GitLabApplicationSettingProjectBuilder();
    }

    public static GitLabApplicationSettingProjectBuilder builder(final GitLabApplicationSettingProject from) {
        return new GitLabApplicationSettingProjectBuilder()
                .projectExportEnabled(from.projectExportEnabled())
                .projectCreateLimit(from.projectCreateLimit())
                .projectImportLimit(from.projectImportLimit())
                .projectExportLimit(from.projectExportLimit())
                .projectExportLimitPerRootNamespace(from.projectExportLimitPerRootNamespace())
                .projectDownloadExportLimit(from.projectDownloadExportLimit())
                .projectRelationsExportLimit(from.projectRelationsExportLimit())
                .projectRelationsExportDownloadLimit(from.projectRelationsExportDownloadLimit())
                .projectRunnerTokenExpirationInterval(from.projectRunnerTokenExpirationInterval())
                .projectApiLimit(from.projectApiLimit())
                .projectInvitedGroupsApiLimit(from.projectInvitedGroupsApiLimit())
                .projectRepositoriesArchiveLimit(from.projectRepositoriesArchiveLimit())
                .projectRepositoriesArchiveUnauthenticatedLimit(from.projectRepositoriesArchiveUnauthenticatedLimit())
                .projectRepositoriesBlameLimit(from.projectRepositoriesBlameLimit())
                .projectRepositoriesBlameUnauthenticatedLimit(from.projectRepositoriesBlameUnauthenticatedLimit())
                .projectRepositoriesBlobsBatchLimit(from.projectRepositoriesBlobsBatchLimit())
                .projectRepositoryCommitsApiLimit(from.projectRepositoryCommitsApiLimit())
                .projectRepositoriesCompareLimit(from.projectRepositoriesCompareLimit())
                .projectRepositoriesCompareUnauthenticatedLimit(from.projectRepositoriesCompareUnauthenticatedLimit())
                .projectMembersApiLimit(from.projectMembersApiLimit())
                .projectHooksCreateLimit(from.projectHooksCreateLimit())
                .projectJobsApiRateLimit(from.projectJobsApiRateLimit())
                .projectSecretsLimit(from.projectSecretsLimit())
                .projectAuditEventsApiLimit(from.projectAuditEventsApiLimit())
                .projectValueStreamAnalyticsLimit(from.projectValueStreamAnalyticsLimit())
                .projectTopicsRequireAuthentication(from.projectTopicsRequireAuthentication());
    }

    public GitLabApplicationSettingProjectBuilder projectExportEnabled(final String projectExportEnabled) {
        this.projectExportEnabled = projectExportEnabled;
        return this;
    }

    public GitLabApplicationSettingProjectBuilder projectCreateLimit(final String projectCreateLimit) {
        this.projectCreateLimit = projectCreateLimit;
        return this;
    }

    public GitLabApplicationSettingProjectBuilder projectImportLimit(final String projectImportLimit) {
        this.projectImportLimit = projectImportLimit;
        return this;
    }

    public GitLabApplicationSettingProjectBuilder projectExportLimit(final String projectExportLimit) {
        this.projectExportLimit = projectExportLimit;
        return this;
    }

    public GitLabApplicationSettingProjectBuilder projectExportLimitPerRootNamespace(final String projectExportLimitPerRootNamespace) {
        this.projectExportLimitPerRootNamespace = projectExportLimitPerRootNamespace;
        return this;
    }

    public GitLabApplicationSettingProjectBuilder projectDownloadExportLimit(final String projectDownloadExportLimit) {
        this.projectDownloadExportLimit = projectDownloadExportLimit;
        return this;
    }

    public GitLabApplicationSettingProjectBuilder projectRelationsExportLimit(final String projectRelationsExportLimit) {
        this.projectRelationsExportLimit = projectRelationsExportLimit;
        return this;
    }

    public GitLabApplicationSettingProjectBuilder projectRelationsExportDownloadLimit(final String projectRelationsExportDownloadLimit) {
        this.projectRelationsExportDownloadLimit = projectRelationsExportDownloadLimit;
        return this;
    }

    public GitLabApplicationSettingProjectBuilder projectRunnerTokenExpirationInterval(final String projectRunnerTokenExpirationInterval) {
        this.projectRunnerTokenExpirationInterval = projectRunnerTokenExpirationInterval;
        return this;
    }

    public GitLabApplicationSettingProjectBuilder projectApiLimit(final String projectApiLimit) {
        this.projectApiLimit = projectApiLimit;
        return this;
    }

    public GitLabApplicationSettingProjectBuilder projectInvitedGroupsApiLimit(final String projectInvitedGroupsApiLimit) {
        this.projectInvitedGroupsApiLimit = projectInvitedGroupsApiLimit;
        return this;
    }

    public GitLabApplicationSettingProjectBuilder projectRepositoriesArchiveLimit(final String projectRepositoriesArchiveLimit) {
        this.projectRepositoriesArchiveLimit = projectRepositoriesArchiveLimit;
        return this;
    }

    public GitLabApplicationSettingProjectBuilder projectRepositoriesArchiveUnauthenticatedLimit(final String projectRepositoriesArchiveUnauthenticatedLimit) {
        this.projectRepositoriesArchiveUnauthenticatedLimit = projectRepositoriesArchiveUnauthenticatedLimit;
        return this;
    }

    public GitLabApplicationSettingProjectBuilder projectRepositoriesBlameLimit(final String projectRepositoriesBlameLimit) {
        this.projectRepositoriesBlameLimit = projectRepositoriesBlameLimit;
        return this;
    }

    public GitLabApplicationSettingProjectBuilder projectRepositoriesBlameUnauthenticatedLimit(final String projectRepositoriesBlameUnauthenticatedLimit) {
        this.projectRepositoriesBlameUnauthenticatedLimit = projectRepositoriesBlameUnauthenticatedLimit;
        return this;
    }

    public GitLabApplicationSettingProjectBuilder projectRepositoriesBlobsBatchLimit(final String projectRepositoriesBlobsBatchLimit) {
        this.projectRepositoriesBlobsBatchLimit = projectRepositoriesBlobsBatchLimit;
        return this;
    }

    public GitLabApplicationSettingProjectBuilder projectRepositoryCommitsApiLimit(final String projectRepositoryCommitsApiLimit) {
        this.projectRepositoryCommitsApiLimit = projectRepositoryCommitsApiLimit;
        return this;
    }

    public GitLabApplicationSettingProjectBuilder projectRepositoriesCompareLimit(final String projectRepositoriesCompareLimit) {
        this.projectRepositoriesCompareLimit = projectRepositoriesCompareLimit;
        return this;
    }

    public GitLabApplicationSettingProjectBuilder projectRepositoriesCompareUnauthenticatedLimit(final String projectRepositoriesCompareUnauthenticatedLimit) {
        this.projectRepositoriesCompareUnauthenticatedLimit = projectRepositoriesCompareUnauthenticatedLimit;
        return this;
    }

    public GitLabApplicationSettingProjectBuilder projectMembersApiLimit(final String projectMembersApiLimit) {
        this.projectMembersApiLimit = projectMembersApiLimit;
        return this;
    }

    public GitLabApplicationSettingProjectBuilder projectHooksCreateLimit(final String projectHooksCreateLimit) {
        this.projectHooksCreateLimit = projectHooksCreateLimit;
        return this;
    }

    public GitLabApplicationSettingProjectBuilder projectJobsApiRateLimit(final String projectJobsApiRateLimit) {
        this.projectJobsApiRateLimit = projectJobsApiRateLimit;
        return this;
    }

    public GitLabApplicationSettingProjectBuilder projectSecretsLimit(final String projectSecretsLimit) {
        this.projectSecretsLimit = projectSecretsLimit;
        return this;
    }

    public GitLabApplicationSettingProjectBuilder projectAuditEventsApiLimit(final String projectAuditEventsApiLimit) {
        this.projectAuditEventsApiLimit = projectAuditEventsApiLimit;
        return this;
    }

    public GitLabApplicationSettingProjectBuilder projectValueStreamAnalyticsLimit(final String projectValueStreamAnalyticsLimit) {
        this.projectValueStreamAnalyticsLimit = projectValueStreamAnalyticsLimit;
        return this;
    }

    public GitLabApplicationSettingProjectBuilder projectTopicsRequireAuthentication(final String projectTopicsRequireAuthentication) {
        this.projectTopicsRequireAuthentication = projectTopicsRequireAuthentication;
        return this;
    }

    public GitLabApplicationSettingProject build() {
        return new GitLabApplicationSettingProject(projectExportEnabled, projectCreateLimit, projectImportLimit, projectExportLimit, projectExportLimitPerRootNamespace, projectDownloadExportLimit, projectRelationsExportLimit, projectRelationsExportDownloadLimit, projectRunnerTokenExpirationInterval, projectApiLimit, projectInvitedGroupsApiLimit, projectRepositoriesArchiveLimit, projectRepositoriesArchiveUnauthenticatedLimit, projectRepositoriesBlameLimit, projectRepositoriesBlameUnauthenticatedLimit, projectRepositoriesBlobsBatchLimit, projectRepositoryCommitsApiLimit, projectRepositoriesCompareLimit, projectRepositoriesCompareUnauthenticatedLimit, projectMembersApiLimit, projectHooksCreateLimit, projectJobsApiRateLimit, projectSecretsLimit, projectAuditEventsApiLimit, projectValueStreamAnalyticsLimit, projectTopicsRequireAuthentication);
    }
}
