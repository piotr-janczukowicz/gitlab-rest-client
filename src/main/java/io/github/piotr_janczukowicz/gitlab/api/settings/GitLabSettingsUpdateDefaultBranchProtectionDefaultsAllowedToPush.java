package io.github.piotr_janczukowicz.gitlab.api.settings;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSettingsUpdateDefaultBranchProtectionDefaultsAllowedToPush(
        GitLabSettingsUpdateBranchProtectionPushAccessLevel accessLevel) {
    public GitLabSettingsUpdateDefaultBranchProtectionDefaultsAllowedToPush {
        requireNonNull(accessLevel, "accessLevel");
    }
}
