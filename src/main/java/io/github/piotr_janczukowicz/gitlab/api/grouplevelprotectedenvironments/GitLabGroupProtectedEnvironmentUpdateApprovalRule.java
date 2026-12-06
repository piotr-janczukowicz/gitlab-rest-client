package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedenvironments;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupProtectedEnvironmentUpdateApprovalRule(
        @Nullable Long userId,
        @Nullable Long groupId,
        @Nullable GitLabGroupProtectedEnvironmentUpdateApprovalRuleGroupInheritanceType groupInheritanceType,
        @Nullable Long id,
        @JsonProperty("_destroy") @Nullable Boolean destroy,
        @Nullable GitLabGroupProtectedEnvironmentUpdateApprovalRuleAccessLevel accessLevel,
        @Nullable Integer requiredApprovals) {}
