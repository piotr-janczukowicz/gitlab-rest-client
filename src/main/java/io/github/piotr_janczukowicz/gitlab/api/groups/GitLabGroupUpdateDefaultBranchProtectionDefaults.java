package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupUpdateDefaultBranchProtectionDefaults(
        @Nullable List<GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToPush> allowedToPush,
        @Nullable Boolean allowForcePush,
        @Nullable List<GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToMerge> allowedToMerge,
        @Nullable Boolean codeOwnerApprovalRequired,
        @Nullable Boolean developerCanInitialPush) {
    public GitLabGroupUpdateDefaultBranchProtectionDefaults {
        allowedToPush = ListUtils.copy(allowedToPush);
        allowedToMerge = ListUtils.copy(allowedToMerge);
    }
}
