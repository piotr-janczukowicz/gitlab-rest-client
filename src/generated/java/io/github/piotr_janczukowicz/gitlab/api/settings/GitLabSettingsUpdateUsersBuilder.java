package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSettingsUpdateUsersBuilder {

    private Integer usersGetByIdLimit;
    private Integer usersApiLimitFollowers;
    private Integer usersApiLimitFollowing;
    private Integer usersApiLimitGpgKey;
    private Integer usersApiLimitGpgKeys;
    private Integer usersApiLimitSshKey;
    private Integer usersApiLimitSshKeys;
    private Integer usersApiLimitStatus;
    private String usersGetByIdLimitAllowlistRaw;

    private GitLabSettingsUpdateUsersBuilder() {}

    public static GitLabSettingsUpdateUsersBuilder builder() {
        return new GitLabSettingsUpdateUsersBuilder();
    }

    public static GitLabSettingsUpdateUsersBuilder builder(final GitLabSettingsUpdateUsers from) {
        return new GitLabSettingsUpdateUsersBuilder()
                .usersGetByIdLimit(from.usersGetByIdLimit())
                .usersApiLimitFollowers(from.usersApiLimitFollowers())
                .usersApiLimitFollowing(from.usersApiLimitFollowing())
                .usersApiLimitGpgKey(from.usersApiLimitGpgKey())
                .usersApiLimitGpgKeys(from.usersApiLimitGpgKeys())
                .usersApiLimitSshKey(from.usersApiLimitSshKey())
                .usersApiLimitSshKeys(from.usersApiLimitSshKeys())
                .usersApiLimitStatus(from.usersApiLimitStatus())
                .usersGetByIdLimitAllowlistRaw(from.usersGetByIdLimitAllowlistRaw());
    }

    public GitLabSettingsUpdateUsersBuilder usersGetByIdLimit(final Integer usersGetByIdLimit) {
        this.usersGetByIdLimit = usersGetByIdLimit;
        return this;
    }

    public GitLabSettingsUpdateUsersBuilder usersApiLimitFollowers(final Integer usersApiLimitFollowers) {
        this.usersApiLimitFollowers = usersApiLimitFollowers;
        return this;
    }

    public GitLabSettingsUpdateUsersBuilder usersApiLimitFollowing(final Integer usersApiLimitFollowing) {
        this.usersApiLimitFollowing = usersApiLimitFollowing;
        return this;
    }

    public GitLabSettingsUpdateUsersBuilder usersApiLimitGpgKey(final Integer usersApiLimitGpgKey) {
        this.usersApiLimitGpgKey = usersApiLimitGpgKey;
        return this;
    }

    public GitLabSettingsUpdateUsersBuilder usersApiLimitGpgKeys(final Integer usersApiLimitGpgKeys) {
        this.usersApiLimitGpgKeys = usersApiLimitGpgKeys;
        return this;
    }

    public GitLabSettingsUpdateUsersBuilder usersApiLimitSshKey(final Integer usersApiLimitSshKey) {
        this.usersApiLimitSshKey = usersApiLimitSshKey;
        return this;
    }

    public GitLabSettingsUpdateUsersBuilder usersApiLimitSshKeys(final Integer usersApiLimitSshKeys) {
        this.usersApiLimitSshKeys = usersApiLimitSshKeys;
        return this;
    }

    public GitLabSettingsUpdateUsersBuilder usersApiLimitStatus(final Integer usersApiLimitStatus) {
        this.usersApiLimitStatus = usersApiLimitStatus;
        return this;
    }

    public GitLabSettingsUpdateUsersBuilder usersGetByIdLimitAllowlistRaw(final String usersGetByIdLimitAllowlistRaw) {
        this.usersGetByIdLimitAllowlistRaw = usersGetByIdLimitAllowlistRaw;
        return this;
    }

    public GitLabSettingsUpdateUsers build() {
        return new GitLabSettingsUpdateUsers(usersGetByIdLimit, usersApiLimitFollowers, usersApiLimitFollowing, usersApiLimitGpgKey, usersApiLimitGpgKeys, usersApiLimitSshKey, usersApiLimitSshKeys, usersApiLimitStatus, usersGetByIdLimitAllowlistRaw);
    }
}
