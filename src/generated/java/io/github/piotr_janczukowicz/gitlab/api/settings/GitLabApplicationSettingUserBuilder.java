package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabApplicationSettingUserBuilder {

    private String userDefaultExternal;
    private String userShowAddSshKeyMessage;
    private String userDefaultInternalRegex;
    private String userOauthApplications;
    private String userDeactivationEmailsEnabled;
    private String userDefaultsToPrivateProfile;
    private String userContributedProjectsApiLimit;
    private String userProjectsApiLimit;
    private String userStarredProjectsApiLimit;
    private String userAddOnAssignmentBulkCreateLimit;

    private GitLabApplicationSettingUserBuilder() {}

    public static GitLabApplicationSettingUserBuilder builder() {
        return new GitLabApplicationSettingUserBuilder();
    }

    public static GitLabApplicationSettingUserBuilder builder(final GitLabApplicationSettingUser from) {
        return new GitLabApplicationSettingUserBuilder()
                .userDefaultExternal(from.userDefaultExternal())
                .userShowAddSshKeyMessage(from.userShowAddSshKeyMessage())
                .userDefaultInternalRegex(from.userDefaultInternalRegex())
                .userOauthApplications(from.userOauthApplications())
                .userDeactivationEmailsEnabled(from.userDeactivationEmailsEnabled())
                .userDefaultsToPrivateProfile(from.userDefaultsToPrivateProfile())
                .userContributedProjectsApiLimit(from.userContributedProjectsApiLimit())
                .userProjectsApiLimit(from.userProjectsApiLimit())
                .userStarredProjectsApiLimit(from.userStarredProjectsApiLimit())
                .userAddOnAssignmentBulkCreateLimit(from.userAddOnAssignmentBulkCreateLimit());
    }

    public GitLabApplicationSettingUserBuilder userDefaultExternal(final String userDefaultExternal) {
        this.userDefaultExternal = userDefaultExternal;
        return this;
    }

    public GitLabApplicationSettingUserBuilder userShowAddSshKeyMessage(final String userShowAddSshKeyMessage) {
        this.userShowAddSshKeyMessage = userShowAddSshKeyMessage;
        return this;
    }

    public GitLabApplicationSettingUserBuilder userDefaultInternalRegex(final String userDefaultInternalRegex) {
        this.userDefaultInternalRegex = userDefaultInternalRegex;
        return this;
    }

    public GitLabApplicationSettingUserBuilder userOauthApplications(final String userOauthApplications) {
        this.userOauthApplications = userOauthApplications;
        return this;
    }

    public GitLabApplicationSettingUserBuilder userDeactivationEmailsEnabled(final String userDeactivationEmailsEnabled) {
        this.userDeactivationEmailsEnabled = userDeactivationEmailsEnabled;
        return this;
    }

    public GitLabApplicationSettingUserBuilder userDefaultsToPrivateProfile(final String userDefaultsToPrivateProfile) {
        this.userDefaultsToPrivateProfile = userDefaultsToPrivateProfile;
        return this;
    }

    public GitLabApplicationSettingUserBuilder userContributedProjectsApiLimit(final String userContributedProjectsApiLimit) {
        this.userContributedProjectsApiLimit = userContributedProjectsApiLimit;
        return this;
    }

    public GitLabApplicationSettingUserBuilder userProjectsApiLimit(final String userProjectsApiLimit) {
        this.userProjectsApiLimit = userProjectsApiLimit;
        return this;
    }

    public GitLabApplicationSettingUserBuilder userStarredProjectsApiLimit(final String userStarredProjectsApiLimit) {
        this.userStarredProjectsApiLimit = userStarredProjectsApiLimit;
        return this;
    }

    public GitLabApplicationSettingUserBuilder userAddOnAssignmentBulkCreateLimit(final String userAddOnAssignmentBulkCreateLimit) {
        this.userAddOnAssignmentBulkCreateLimit = userAddOnAssignmentBulkCreateLimit;
        return this;
    }

    public GitLabApplicationSettingUser build() {
        return new GitLabApplicationSettingUser(userDefaultExternal, userShowAddSshKeyMessage, userDefaultInternalRegex, userOauthApplications, userDeactivationEmailsEnabled, userDefaultsToPrivateProfile, userContributedProjectsApiLimit, userProjectsApiLimit, userStarredProjectsApiLimit, userAddOnAssignmentBulkCreateLimit);
    }
}
