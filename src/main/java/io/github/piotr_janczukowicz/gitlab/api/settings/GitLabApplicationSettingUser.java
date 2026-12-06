package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabApplicationSettingUser(
        @Nullable String userDefaultExternal,
        @Nullable String userShowAddSshKeyMessage,
        @Nullable String userDefaultInternalRegex,
        @Nullable String userOauthApplications,
        @Nullable String userDeactivationEmailsEnabled,
        @Nullable String userDefaultsToPrivateProfile,
        @Nullable String userContributedProjectsApiLimit,
        @Nullable String userProjectsApiLimit,
        @Nullable String userStarredProjectsApiLimit,
        @Nullable String userAddOnAssignmentBulkCreateLimit) {}
