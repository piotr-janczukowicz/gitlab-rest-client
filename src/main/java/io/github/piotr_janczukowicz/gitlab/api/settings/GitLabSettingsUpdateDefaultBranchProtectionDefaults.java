package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSettingsUpdateDefaultBranchProtectionDefaults(
        @Nullable List<GitLabSettingsUpdateDefaultBranchProtectionDefaultsAllowedToPush> allowedToPush,
        @Nullable Boolean allowForcePush,
        @Nullable List<GitLabSettingsUpdateDefaultBranchProtectionDefaultsAllowedToMerge> allowedToMerge,
        @Nullable Boolean codeOwnerApprovalRequired,
        @Nullable Boolean developerCanInitialPush) {
    public GitLabSettingsUpdateDefaultBranchProtectionDefaults {
        allowedToPush = ListUtils.copy(allowedToPush);
        allowedToMerge = ListUtils.copy(allowedToMerge);
    }
}
