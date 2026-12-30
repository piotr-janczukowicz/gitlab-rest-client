package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSettingsUpdateUser(
        @Nullable Boolean userDeactivationEmailsEnabled,
        @Nullable Integer userContributedProjectsApiLimit,
        @Nullable Boolean userDefaultExternal,
        @Nullable String userDefaultInternalRegex,
        @Nullable Boolean userDefaultsToPrivateProfile,
        @Nullable Boolean userOauthApplications,
        @Nullable Integer userProjectsApiLimit,
        @Nullable Boolean userShowAddSshKeyMessage,
        @Nullable Integer userStarredProjectsApiLimit,
        @Nullable Integer userAddOnAssignmentBulkCreateLimit) {}
