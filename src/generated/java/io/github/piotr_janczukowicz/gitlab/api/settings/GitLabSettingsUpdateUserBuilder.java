package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSettingsUpdateUserBuilder {

    private Boolean userDeactivationEmailsEnabled;
    private Integer userContributedProjectsApiLimit;
    private Boolean userDefaultExternal;
    private String userDefaultInternalRegex;
    private Boolean userDefaultsToPrivateProfile;
    private Boolean userOauthApplications;
    private Integer userProjectsApiLimit;
    private Boolean userShowAddSshKeyMessage;
    private Integer userStarredProjectsApiLimit;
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

    public GitLabSettingsUpdateUserBuilder userContributedProjectsApiLimit(final Integer userContributedProjectsApiLimit) {
        this.userContributedProjectsApiLimit = userContributedProjectsApiLimit;
        return this;
    }

    public GitLabSettingsUpdateUserBuilder userDefaultExternal(final Boolean userDefaultExternal) {
        this.userDefaultExternal = userDefaultExternal;
        return this;
    }

    public GitLabSettingsUpdateUserBuilder userDefaultInternalRegex(final String userDefaultInternalRegex) {
        this.userDefaultInternalRegex = userDefaultInternalRegex;
        return this;
    }

    public GitLabSettingsUpdateUserBuilder userDefaultsToPrivateProfile(final Boolean userDefaultsToPrivateProfile) {
        this.userDefaultsToPrivateProfile = userDefaultsToPrivateProfile;
        return this;
    }

    public GitLabSettingsUpdateUserBuilder userOauthApplications(final Boolean userOauthApplications) {
        this.userOauthApplications = userOauthApplications;
        return this;
    }

    public GitLabSettingsUpdateUserBuilder userProjectsApiLimit(final Integer userProjectsApiLimit) {
        this.userProjectsApiLimit = userProjectsApiLimit;
        return this;
    }

    public GitLabSettingsUpdateUserBuilder userShowAddSshKeyMessage(final Boolean userShowAddSshKeyMessage) {
        this.userShowAddSshKeyMessage = userShowAddSshKeyMessage;
        return this;
    }

    public GitLabSettingsUpdateUserBuilder userStarredProjectsApiLimit(final Integer userStarredProjectsApiLimit) {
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
