package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabApplicationSettingUsersBuilder {

    private String usersGetByIdLimit;
    private String usersGetByIdLimitAllowlistRaw;
    private String usersApiLimitFollowers;
    private String usersApiLimitFollowing;
    private String usersApiLimitStatus;
    private String usersApiLimitSshKeys;
    private String usersApiLimitSshKey;
    private String usersApiLimitGpgKeys;
    private String usersApiLimitGpgKey;

    private GitLabApplicationSettingUsersBuilder() {}

    public static GitLabApplicationSettingUsersBuilder builder() {
        return new GitLabApplicationSettingUsersBuilder();
    }

    public static GitLabApplicationSettingUsersBuilder builder(final GitLabApplicationSettingUsers from) {
        return new GitLabApplicationSettingUsersBuilder()
                .usersGetByIdLimit(from.usersGetByIdLimit())
                .usersGetByIdLimitAllowlistRaw(from.usersGetByIdLimitAllowlistRaw())
                .usersApiLimitFollowers(from.usersApiLimitFollowers())
                .usersApiLimitFollowing(from.usersApiLimitFollowing())
                .usersApiLimitStatus(from.usersApiLimitStatus())
                .usersApiLimitSshKeys(from.usersApiLimitSshKeys())
                .usersApiLimitSshKey(from.usersApiLimitSshKey())
                .usersApiLimitGpgKeys(from.usersApiLimitGpgKeys())
                .usersApiLimitGpgKey(from.usersApiLimitGpgKey());
    }

    public GitLabApplicationSettingUsersBuilder usersGetByIdLimit(final String usersGetByIdLimit) {
        this.usersGetByIdLimit = usersGetByIdLimit;
        return this;
    }

    public GitLabApplicationSettingUsersBuilder usersGetByIdLimitAllowlistRaw(final String usersGetByIdLimitAllowlistRaw) {
        this.usersGetByIdLimitAllowlistRaw = usersGetByIdLimitAllowlistRaw;
        return this;
    }

    public GitLabApplicationSettingUsersBuilder usersApiLimitFollowers(final String usersApiLimitFollowers) {
        this.usersApiLimitFollowers = usersApiLimitFollowers;
        return this;
    }

    public GitLabApplicationSettingUsersBuilder usersApiLimitFollowing(final String usersApiLimitFollowing) {
        this.usersApiLimitFollowing = usersApiLimitFollowing;
        return this;
    }

    public GitLabApplicationSettingUsersBuilder usersApiLimitStatus(final String usersApiLimitStatus) {
        this.usersApiLimitStatus = usersApiLimitStatus;
        return this;
    }

    public GitLabApplicationSettingUsersBuilder usersApiLimitSshKeys(final String usersApiLimitSshKeys) {
        this.usersApiLimitSshKeys = usersApiLimitSshKeys;
        return this;
    }

    public GitLabApplicationSettingUsersBuilder usersApiLimitSshKey(final String usersApiLimitSshKey) {
        this.usersApiLimitSshKey = usersApiLimitSshKey;
        return this;
    }

    public GitLabApplicationSettingUsersBuilder usersApiLimitGpgKeys(final String usersApiLimitGpgKeys) {
        this.usersApiLimitGpgKeys = usersApiLimitGpgKeys;
        return this;
    }

    public GitLabApplicationSettingUsersBuilder usersApiLimitGpgKey(final String usersApiLimitGpgKey) {
        this.usersApiLimitGpgKey = usersApiLimitGpgKey;
        return this;
    }

    public GitLabApplicationSettingUsers build() {
        return new GitLabApplicationSettingUsers(usersGetByIdLimit, usersGetByIdLimitAllowlistRaw, usersApiLimitFollowers, usersApiLimitFollowing, usersApiLimitStatus, usersApiLimitSshKeys, usersApiLimitSshKey, usersApiLimitGpgKeys, usersApiLimitGpgKey);
    }
}
