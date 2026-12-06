package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabApplicationSettingUsers(
        @Nullable String usersGetByIdLimit,
        @Nullable String usersGetByIdLimitAllowlistRaw,
        @Nullable String usersApiLimitFollowers,
        @Nullable String usersApiLimitFollowing,
        @Nullable String usersApiLimitStatus,
        @Nullable String usersApiLimitSshKeys,
        @Nullable String usersApiLimitSshKey,
        @Nullable String usersApiLimitGpgKeys,
        @Nullable String usersApiLimitGpgKey) {}
