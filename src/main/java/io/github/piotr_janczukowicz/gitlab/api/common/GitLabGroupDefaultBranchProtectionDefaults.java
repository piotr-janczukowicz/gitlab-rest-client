package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupDefaultBranchProtectionDefaults(
        @Nullable List<GitLabGroupDefaultBranchProtectionDefaultsAllowedToPush> allowedToPush,
        @Nullable Boolean allowForcePush,
        @Nullable List<GitLabGroupDefaultBranchProtectionDefaultsAllowedToMerge> allowedToMerge,
        @Nullable Boolean codeOwnerApprovalRequired,
        @Nullable Boolean developerCanInitialPush) {}
