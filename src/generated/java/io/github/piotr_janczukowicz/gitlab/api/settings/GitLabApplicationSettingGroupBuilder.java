package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabApplicationSettingGroupBuilder {

    private String groupCreateLimit;
    private String groupImportLimit;
    private String groupExportLimit;
    private String groupDownloadExportLimit;
    private String groupRelationsExportLimit;
    private String groupRelationsExportDownloadLimit;
    private String groupRunnerTokenExpirationInterval;
    private String groupApiLimit;
    private String groupArchiveUnarchiveApiLimit;
    private String groupInvitedGroupsApiLimit;
    private String groupSharedGroupsApiLimit;
    private String groupProjectsApiLimit;
    private String groupHooksCreateLimit;
    private String groupSecretsLimit;
    private String groupAuditEventsApiLimit;
    private String groupOwnersCanManageDefaultBranchProtection;

    private GitLabApplicationSettingGroupBuilder() {}

    public static GitLabApplicationSettingGroupBuilder builder() {
        return new GitLabApplicationSettingGroupBuilder();
    }

    public static GitLabApplicationSettingGroupBuilder builder(final GitLabApplicationSettingGroup from) {
        return new GitLabApplicationSettingGroupBuilder()
                .groupCreateLimit(from.groupCreateLimit())
                .groupImportLimit(from.groupImportLimit())
                .groupExportLimit(from.groupExportLimit())
                .groupDownloadExportLimit(from.groupDownloadExportLimit())
                .groupRelationsExportLimit(from.groupRelationsExportLimit())
                .groupRelationsExportDownloadLimit(from.groupRelationsExportDownloadLimit())
                .groupRunnerTokenExpirationInterval(from.groupRunnerTokenExpirationInterval())
                .groupApiLimit(from.groupApiLimit())
                .groupArchiveUnarchiveApiLimit(from.groupArchiveUnarchiveApiLimit())
                .groupInvitedGroupsApiLimit(from.groupInvitedGroupsApiLimit())
                .groupSharedGroupsApiLimit(from.groupSharedGroupsApiLimit())
                .groupProjectsApiLimit(from.groupProjectsApiLimit())
                .groupHooksCreateLimit(from.groupHooksCreateLimit())
                .groupSecretsLimit(from.groupSecretsLimit())
                .groupAuditEventsApiLimit(from.groupAuditEventsApiLimit())
                .groupOwnersCanManageDefaultBranchProtection(from.groupOwnersCanManageDefaultBranchProtection());
    }

    public GitLabApplicationSettingGroupBuilder groupCreateLimit(final String groupCreateLimit) {
        this.groupCreateLimit = groupCreateLimit;
        return this;
    }

    public GitLabApplicationSettingGroupBuilder groupImportLimit(final String groupImportLimit) {
        this.groupImportLimit = groupImportLimit;
        return this;
    }

    public GitLabApplicationSettingGroupBuilder groupExportLimit(final String groupExportLimit) {
        this.groupExportLimit = groupExportLimit;
        return this;
    }

    public GitLabApplicationSettingGroupBuilder groupDownloadExportLimit(final String groupDownloadExportLimit) {
        this.groupDownloadExportLimit = groupDownloadExportLimit;
        return this;
    }

    public GitLabApplicationSettingGroupBuilder groupRelationsExportLimit(final String groupRelationsExportLimit) {
        this.groupRelationsExportLimit = groupRelationsExportLimit;
        return this;
    }

    public GitLabApplicationSettingGroupBuilder groupRelationsExportDownloadLimit(final String groupRelationsExportDownloadLimit) {
        this.groupRelationsExportDownloadLimit = groupRelationsExportDownloadLimit;
        return this;
    }

    public GitLabApplicationSettingGroupBuilder groupRunnerTokenExpirationInterval(final String groupRunnerTokenExpirationInterval) {
        this.groupRunnerTokenExpirationInterval = groupRunnerTokenExpirationInterval;
        return this;
    }

    public GitLabApplicationSettingGroupBuilder groupApiLimit(final String groupApiLimit) {
        this.groupApiLimit = groupApiLimit;
        return this;
    }

    public GitLabApplicationSettingGroupBuilder groupArchiveUnarchiveApiLimit(final String groupArchiveUnarchiveApiLimit) {
        this.groupArchiveUnarchiveApiLimit = groupArchiveUnarchiveApiLimit;
        return this;
    }

    public GitLabApplicationSettingGroupBuilder groupInvitedGroupsApiLimit(final String groupInvitedGroupsApiLimit) {
        this.groupInvitedGroupsApiLimit = groupInvitedGroupsApiLimit;
        return this;
    }

    public GitLabApplicationSettingGroupBuilder groupSharedGroupsApiLimit(final String groupSharedGroupsApiLimit) {
        this.groupSharedGroupsApiLimit = groupSharedGroupsApiLimit;
        return this;
    }

    public GitLabApplicationSettingGroupBuilder groupProjectsApiLimit(final String groupProjectsApiLimit) {
        this.groupProjectsApiLimit = groupProjectsApiLimit;
        return this;
    }

    public GitLabApplicationSettingGroupBuilder groupHooksCreateLimit(final String groupHooksCreateLimit) {
        this.groupHooksCreateLimit = groupHooksCreateLimit;
        return this;
    }

    public GitLabApplicationSettingGroupBuilder groupSecretsLimit(final String groupSecretsLimit) {
        this.groupSecretsLimit = groupSecretsLimit;
        return this;
    }

    public GitLabApplicationSettingGroupBuilder groupAuditEventsApiLimit(final String groupAuditEventsApiLimit) {
        this.groupAuditEventsApiLimit = groupAuditEventsApiLimit;
        return this;
    }

    public GitLabApplicationSettingGroupBuilder groupOwnersCanManageDefaultBranchProtection(final String groupOwnersCanManageDefaultBranchProtection) {
        this.groupOwnersCanManageDefaultBranchProtection = groupOwnersCanManageDefaultBranchProtection;
        return this;
    }

    public GitLabApplicationSettingGroup build() {
        return new GitLabApplicationSettingGroup(groupCreateLimit, groupImportLimit, groupExportLimit, groupDownloadExportLimit, groupRelationsExportLimit, groupRelationsExportDownloadLimit, groupRunnerTokenExpirationInterval, groupApiLimit, groupArchiveUnarchiveApiLimit, groupInvitedGroupsApiLimit, groupSharedGroupsApiLimit, groupProjectsApiLimit, groupHooksCreateLimit, groupSecretsLimit, groupAuditEventsApiLimit, groupOwnersCanManageDefaultBranchProtection);
    }
}
