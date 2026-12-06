package io.github.piotr_janczukowicz.gitlab.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupDefaultBranchProtectionDefaultsAllowedToMerge(
        GitLabGroupDefaultBranchProtectionDefaultsAllowedToMergeAccessLevel accessLevel) {
    public GitLabGroupDefaultBranchProtectionDefaultsAllowedToMerge {
        requireNonNull(accessLevel, "accessLevel");
    }
}
