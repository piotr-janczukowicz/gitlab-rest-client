package io.github.piotr_janczukowicz.gitlab.api.protectedenvironments;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectProtectedEnvironmentCreateApprovalRule(
        @Nullable Long userId,
        @Nullable Long groupId,
        @Nullable GitLabProjectProtectedEnvironmentCreateApprovalRuleGroupInheritanceType groupInheritanceType,
        @Nullable Long id,
        @JsonProperty("_destroy") @Nullable Boolean destroy,
        @Nullable GitLabProjectProtectedEnvironmentCreateApprovalRuleAccessLevel accessLevel,
        @Nullable Integer requiredApprovals) {}
