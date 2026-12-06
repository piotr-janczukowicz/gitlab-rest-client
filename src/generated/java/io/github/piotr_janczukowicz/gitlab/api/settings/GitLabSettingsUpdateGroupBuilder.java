package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSettingsUpdateGroupBuilder {

    private Integer groupRunnerTokenExpirationInterval;
    private Integer groupRelationsExportLimit;
    private Integer groupRelationsExportDownloadLimit;
    private String groupApiLimit;
    private String groupArchiveUnarchiveApiLimit;
    private String groupCreateLimit;
    private String groupHooksCreateLimit;
    private String groupDownloadExportLimit;
    private String groupExportLimit;
    private String groupImportLimit;
    private String groupInvitedGroupsApiLimit;
    private String groupProjectsApiLimit;
    private String groupSharedGroupsApiLimit;
    private Integer groupAuditEventsApiLimit;
    private Boolean groupOwnersCanManageDefaultBranchProtection;
    private String groupSecretsLimit;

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

    public GitLabSettingsUpdateGroupBuilder groupApiLimit(final String groupApiLimit) {
        this.groupApiLimit = groupApiLimit;
        return this;
    }

    public GitLabSettingsUpdateGroupBuilder groupArchiveUnarchiveApiLimit(final String groupArchiveUnarchiveApiLimit) {
        this.groupArchiveUnarchiveApiLimit = groupArchiveUnarchiveApiLimit;
        return this;
    }

    public GitLabSettingsUpdateGroupBuilder groupCreateLimit(final String groupCreateLimit) {
        this.groupCreateLimit = groupCreateLimit;
        return this;
    }

    public GitLabSettingsUpdateGroupBuilder groupHooksCreateLimit(final String groupHooksCreateLimit) {
        this.groupHooksCreateLimit = groupHooksCreateLimit;
        return this;
    }

    public GitLabSettingsUpdateGroupBuilder groupDownloadExportLimit(final String groupDownloadExportLimit) {
        this.groupDownloadExportLimit = groupDownloadExportLimit;
        return this;
    }

    public GitLabSettingsUpdateGroupBuilder groupExportLimit(final String groupExportLimit) {
        this.groupExportLimit = groupExportLimit;
        return this;
    }

    public GitLabSettingsUpdateGroupBuilder groupImportLimit(final String groupImportLimit) {
        this.groupImportLimit = groupImportLimit;
        return this;
    }

    public GitLabSettingsUpdateGroupBuilder groupInvitedGroupsApiLimit(final String groupInvitedGroupsApiLimit) {
        this.groupInvitedGroupsApiLimit = groupInvitedGroupsApiLimit;
        return this;
    }

    public GitLabSettingsUpdateGroupBuilder groupProjectsApiLimit(final String groupProjectsApiLimit) {
        this.groupProjectsApiLimit = groupProjectsApiLimit;
        return this;
    }

    public GitLabSettingsUpdateGroupBuilder groupSharedGroupsApiLimit(final String groupSharedGroupsApiLimit) {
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

    public GitLabSettingsUpdateGroupBuilder groupSecretsLimit(final String groupSecretsLimit) {
        this.groupSecretsLimit = groupSecretsLimit;
        return this;
    }

    public GitLabSettingsUpdateGroup build() {
        return new GitLabSettingsUpdateGroup(groupRunnerTokenExpirationInterval, groupRelationsExportLimit, groupRelationsExportDownloadLimit, groupApiLimit, groupArchiveUnarchiveApiLimit, groupCreateLimit, groupHooksCreateLimit, groupDownloadExportLimit, groupExportLimit, groupImportLimit, groupInvitedGroupsApiLimit, groupProjectsApiLimit, groupSharedGroupsApiLimit, groupAuditEventsApiLimit, groupOwnersCanManageDefaultBranchProtection, groupSecretsLimit);
    }
}
