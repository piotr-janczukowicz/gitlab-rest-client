package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSettingsUpdateUsers(
        @Nullable Integer usersGetByIdLimit,
        @Nullable String usersApiLimitFollowers,
        @Nullable String usersApiLimitFollowing,
        @Nullable String usersApiLimitGpgKey,
        @Nullable String usersApiLimitGpgKeys,
        @Nullable String usersApiLimitSshKey,
        @Nullable String usersApiLimitSshKeys,
        @Nullable String usersApiLimitStatus,
        @Nullable String usersGetByIdLimitAllowlistRaw) {}
