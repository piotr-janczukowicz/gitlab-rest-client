package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSettingsUpdateUser(
        @Nullable Boolean userDeactivationEmailsEnabled,
        @Nullable String userContributedProjectsApiLimit,
        @Nullable String userDefaultExternal,
        @Nullable String userDefaultInternalRegex,
        @Nullable String userDefaultsToPrivateProfile,
        @Nullable String userOauthApplications,
        @Nullable String userProjectsApiLimit,
        @Nullable String userShowAddSshKeyMessage,
        @Nullable String userStarredProjectsApiLimit,
        @Nullable Integer userAddOnAssignmentBulkCreateLimit) {}
