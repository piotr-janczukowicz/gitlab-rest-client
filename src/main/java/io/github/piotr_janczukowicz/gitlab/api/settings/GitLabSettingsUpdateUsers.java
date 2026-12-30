package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSettingsUpdateUsers(
        @Nullable Integer usersGetByIdLimit,
        @Nullable Integer usersApiLimitFollowers,
        @Nullable Integer usersApiLimitFollowing,
        @Nullable Integer usersApiLimitGpgKey,
        @Nullable Integer usersApiLimitGpgKeys,
        @Nullable Integer usersApiLimitSshKey,
        @Nullable Integer usersApiLimitSshKeys,
        @Nullable Integer usersApiLimitStatus,
        @Nullable String usersGetByIdLimitAllowlistRaw) {}
