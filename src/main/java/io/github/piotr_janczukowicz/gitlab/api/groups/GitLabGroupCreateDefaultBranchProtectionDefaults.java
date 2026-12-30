package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupCreateDefaultBranchProtectionDefaults(
        @Nullable List<GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToPush> allowedToPush,
        @Nullable Boolean allowForcePush,
        @Nullable List<GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToMerge> allowedToMerge,
        @Nullable Boolean codeOwnerApprovalRequired,
        @Nullable Boolean developerCanInitialPush) {
    public GitLabGroupCreateDefaultBranchProtectionDefaults {
        allowedToPush = ListUtils.copy(allowedToPush);
        allowedToMerge = ListUtils.copy(allowedToMerge);
    }
}
