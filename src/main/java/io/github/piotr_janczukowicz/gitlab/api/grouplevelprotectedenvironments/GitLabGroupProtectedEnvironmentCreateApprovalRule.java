package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedenvironments;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupProtectedEnvironmentCreateApprovalRule(
        @Nullable Long userId,
        @Nullable Long groupId,
        @Nullable GitLabGroupProtectedEnvironmentCreateApprovalRuleGroupInheritanceType groupInheritanceType,
        @Nullable Long id,
        @JsonProperty("_destroy") @Nullable Boolean destroy,
        @Nullable GitLabGroupProtectedEnvironmentCreateApprovalRuleAccessLevel accessLevel,
        @Nullable Integer requiredApprovals) {}
