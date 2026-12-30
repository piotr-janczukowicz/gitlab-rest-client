package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSettingsUpdateGroupBuilder {

    private Integer groupRunnerTokenExpirationInterval;
    private Integer groupRelationsExportLimit;
    private Integer groupRelationsExportDownloadLimit;
    private Integer groupApiLimit;
    private Integer groupArchiveUnarchiveApiLimit;
    private Integer groupCreateLimit;
    private Integer groupHooksCreateLimit;
    private Integer groupDownloadExportLimit;
    private Integer groupExportLimit;
    private Integer groupImportLimit;
    private Integer groupInvitedGroupsApiLimit;
    private Integer groupProjectsApiLimit;
    private Integer groupSharedGroupsApiLimit;
    private Integer groupAuditEventsApiLimit;
    private Boolean groupOwnersCanManageDefaultBranchProtection;
    private Integer groupSecretsLimit;

    private GitLabSettingsUpdateGroupBuilder() {}

    public static GitLabSettingsUpdateGroupBuilder builder() {
        return new GitLabSettingsUpdateGroupBuilder();
    }

    public static GitLabSettingsUpdateGroupBuilder builder(final GitLabSettingsUpdateGroup from) {
        return new GitLabSettingsUpdateGroupBuilder()
                .groupRunnerTokenExpirationInterval(from.groupRunnerTokenExpirationInterval())
                .groupRelationsExportLimit(from.groupRelationsExportLimit())
                .groupRelationsExportDownloadLimit(from.groupRelationsExportDownloadLimit())
                .groupApiLimit(from.groupApiLimit())
                .groupArchiveUnarchiveApiLimit(from.groupArchiveUnarchiveApiLimit())
                .groupCreateLimit(from.groupCreateLimit())
                .groupHooksCreateLimit(from.groupHooksCreateLimit())
                .groupDownloadExportLimit(from.groupDownloadExportLimit())
                .groupExportLimit(from.groupExportLimit())
                .groupImportLimit(from.groupImportLimit())
                .groupInvitedGroupsApiLimit(from.groupInvitedGroupsApiLimit())
                .groupProjectsApiLimit(from.groupProjectsApiLimit())
                .groupSharedGroupsApiLimit(from.groupSharedGroupsApiLimit())
                .groupAuditEventsApiLimit(from.groupAuditEventsApiLimit())
                .groupOwnersCanManageDefaultBranchProtection(from.groupOwnersCanManageDefaultBranchProtection())
                .groupSecretsLimit(from.groupSecretsLimit());
    }

    public GitLabSettingsUpdateGroupBuilder groupRunnerTokenExpirationInterval(final Integer groupRunnerTokenExpirationInterval) {
        this.groupRunnerTokenExpirationInterval = groupRunnerTokenExpirationInterval;
        return this;
    }

    public GitLabSettingsUpdateGroupBuilder groupRelationsExportLimit(final Integer groupRelationsExportLimit) {
        this.groupRelationsExportLimit = groupRelationsExportLimit;
        return this;
    }

    public GitLabSettingsUpdateGroupBuilder groupRelationsExportDownloadLimit(final Integer groupRelationsExportDownloadLimit) {
        this.groupRelationsExportDownloadLimit = groupRelationsExportDownloadLimit;
        return this;
    }

    public GitLabSettingsUpdateGroupBuilder groupApiLimit(final Integer groupApiLimit) {
        this.groupApiLimit = groupApiLimit;
        return this;
    }

    public GitLabSettingsUpdateGroupBuilder groupArchiveUnarchiveApiLimit(final Integer groupArchiveUnarchiveApiLimit) {
        this.groupArchiveUnarchiveApiLimit = groupArchiveUnarchiveApiLimit;
        return this;
    }

    public GitLabSettingsUpdateGroupBuilder groupCreateLimit(final Integer groupCreateLimit) {
        this.groupCreateLimit = groupCreateLimit;
        return this;
    }

    public GitLabSettingsUpdateGroupBuilder groupHooksCreateLimit(final Integer groupHooksCreateLimit) {
        this.groupHooksCreateLimit = groupHooksCreateLimit;
        return this;
    }

    public GitLabSettingsUpdateGroupBuilder groupDownloadExportLimit(final Integer groupDownloadExportLimit) {
        this.groupDownloadExportLimit = groupDownloadExportLimit;
        return this;
    }

    public GitLabSettingsUpdateGroupBuilder groupExportLimit(final Integer groupExportLimit) {
        this.groupExportLimit = groupExportLimit;
        return this;
    }

    public GitLabSettingsUpdateGroupBuilder groupImportLimit(final Integer groupImportLimit) {
        this.groupImportLimit = groupImportLimit;
        return this;
    }

    public GitLabSettingsUpdateGroupBuilder groupInvitedGroupsApiLimit(final Integer groupInvitedGroupsApiLimit) {
        this.groupInvitedGroupsApiLimit = groupInvitedGroupsApiLimit;
        return this;
    }

    public GitLabSettingsUpdateGroupBuilder groupProjectsApiLimit(final Integer groupProjectsApiLimit) {
        this.groupProjectsApiLimit = groupProjectsApiLimit;
        return this;
    }

    public GitLabSettingsUpdateGroupBuilder groupSharedGroupsApiLimit(final Integer groupSharedGroupsApiLimit) {
        this.groupSharedGroupsApiLimit = groupSharedGroupsApiLimit;
        return this;
    }

    public GitLabSettingsUpdateGroupBuilder groupAuditEventsApiLimit(final Integer groupAuditEventsApiLimit) {
        this.groupAuditEventsApiLimit = groupAuditEventsApiLimit;
        return this;
    }

    public GitLabSettingsUpdateGroupBuilder groupOwnersCanManageDefaultBranchProtection(final Boolean groupOwnersCanManageDefaultBranchProtection) {
        this.groupOwnersCanManageDefaultBranchProtection = groupOwnersCanManageDefaultBranchProtection;
        return this;
    }

    public GitLabSettingsUpdateGroupBuilder groupSecretsLimit(final Integer groupSecretsLimit) {
        this.groupSecretsLimit = groupSecretsLimit;
        return this;
    }

    public GitLabSettingsUpdateGroup build() {
        return new GitLabSettingsUpdateGroup(groupRunnerTokenExpirationInterval, groupRelationsExportLimit, groupRelationsExportDownloadLimit, groupApiLimit, groupArchiveUnarchiveApiLimit, groupCreateLimit, groupHooksCreateLimit, groupDownloadExportLimit, groupExportLimit, groupImportLimit, groupInvitedGroupsApiLimit, groupProjectsApiLimit, groupSharedGroupsApiLimit, groupAuditEventsApiLimit, groupOwnersCanManageDefaultBranchProtection, groupSecretsLimit);
    }
}
