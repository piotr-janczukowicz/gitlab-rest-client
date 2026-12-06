package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProtectedEnvironment(
        @Nullable String name,
        @Nullable List<GitLabProtectedEnvironmentsDeployAccessLevel> deployAccessLevels,
        @Nullable Integer requiredApprovalCount,
        @Nullable List<GitLabProtectedEnvironmentsApprovalRule> approvalRules) {}
