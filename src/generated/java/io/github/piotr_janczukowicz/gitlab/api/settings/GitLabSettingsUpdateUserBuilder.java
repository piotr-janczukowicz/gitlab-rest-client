package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSettingsUpdateUserBuilder {

    private Boolean userDeactivationEmailsEnabled;
    private String userContributedProjectsApiLimit;
    private String userDefaultExternal;
    private String userDefaultInternalRegex;
    private String userDefaultsToPrivateProfile;
    private String userOauthApplications;
    private String userProjectsApiLimit;
    private String userShowAddSshKeyMessage;
    private String userStarredProjectsApiLimit;
    private Integer userAddOnAssignmentBulkCreateLimit;

    private GitLabSettingsUpdateUserBuilder() {}

    public static GitLabSettingsUpdateUserBuilder builder() {
        return new GitLabSettingsUpdateUserBuilder();
    }

    public static GitLabSettingsUpdateUserBuilder builder(final GitLabSettingsUpdateUser from) {
        return new GitLabSettingsUpdateUserBuilder()
                .userDeactivationEmailsEnabled(from.userDeactivationEmailsEnabled())
                .userContributedProjectsApiLimit(from.userContributedProjectsApiLimit())
                .userDefaultExternal(from.userDefaultExternal())
                .userDefaultInternalRegex(from.userDefaultInternalRegex())
                .userDefaultsToPrivateProfile(from.userDefaultsToPrivateProfile())
                .userOauthApplications(from.userOauthApplications())
                .userProjectsApiLimit(from.userProjectsApiLimit())
                .userShowAddSshKeyMessage(from.userShowAddSshKeyMessage())
                .userStarredProjectsApiLimit(from.userStarredProjectsApiLimit())
                .userAddOnAssignmentBulkCreateLimit(from.userAddOnAssignmentBulkCreateLimit());
    }

    public GitLabSettingsUpdateUserBuilder userDeactivationEmailsEnabled(final Boolean userDeactivationEmailsEnabled) {
        this.userDeactivationEmailsEnabled = userDeactivationEmailsEnabled;
        return this;
    }

    public GitLabSettingsUpdateUserBuilder userContributedProjectsApiLimit(final String userContributedProjectsApiLimit) {
        this.userContributedProjectsApiLimit = userContributedProjectsApiLimit;
        return this;
    }

    public GitLabSettingsUpdateUserBuilder userDefaultExternal(final String userDefaultExternal) {
        this.userDefaultExternal = userDefaultExternal;
        return this;
    }

    public GitLabSettingsUpdateUserBuilder userDefaultInternalRegex(final String userDefaultInternalRegex) {
        this.userDefaultInternalRegex = userDefaultInternalRegex;
        return this;
    }

    public GitLabSettingsUpdateUserBuilder userDefaultsToPrivateProfile(final String userDefaultsToPrivateProfile) {
        this.userDefaultsToPrivateProfile = userDefaultsToPrivateProfile;
        return this;
    }

    public GitLabSettingsUpdateUserBuilder userOauthApplications(final String userOauthApplications) {
        this.userOauthApplications = userOauthApplications;
        return this;
    }

    public GitLabSettingsUpdateUserBuilder userProjectsApiLimit(final String userProjectsApiLimit) {
        this.userProjectsApiLimit = userProjectsApiLimit;
        return this;
    }

    public GitLabSettingsUpdateUserBuilder userShowAddSshKeyMessage(final String userShowAddSshKeyMessage) {
        this.userShowAddSshKeyMessage = userShowAddSshKeyMessage;
        return this;
    }

    public GitLabSettingsUpdateUserBuilder userStarredProjectsApiLimit(final String userStarredProjectsApiLimit) {
        this.userStarredProjectsApiLimit = userStarredProjectsApiLimit;
        return this;
    }

    public GitLabSettingsUpdateUserBuilder userAddOnAssignmentBulkCreateLimit(final Integer userAddOnAssignmentBulkCreateLimit) {
        this.userAddOnAssignmentBulkCreateLimit = userAddOnAssignmentBulkCreateLimit;
        return this;
    }

    public GitLabSettingsUpdateUser build() {
        return new GitLabSettingsUpdateUser(userDeactivationEmailsEnabled, userContributedProjectsApiLimit, userDefaultExternal, userDefaultInternalRegex, userDefaultsToPrivateProfile, userOauthApplications, userProjectsApiLimit, userShowAddSshKeyMessage, userStarredProjectsApiLimit, userAddOnAssignmentBulkCreateLimit);
    }
}
