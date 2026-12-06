package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProtectedEnvironmentsApprovalRule(
        @Nullable Long id,
        @Nullable Long userId,
        @Nullable Long groupId,
        @Nullable Integer accessLevel,
        @Nullable String accessLevelDescription,
        @Nullable Integer requiredApprovals,
        @Nullable Integer groupInheritanceType) {}
