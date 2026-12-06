package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedenvironments;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupProtectedEnvironmentUpdatePayload(
        @Deprecated @Nullable Integer requiredApprovalCount,
        @Nullable List<GitLabGroupProtectedEnvironmentUpdateDeployAccessLevel> deployAccessLevels,
        @Nullable List<GitLabGroupProtectedEnvironmentUpdateApprovalRule> approvalRules) {
    public GitLabGroupProtectedEnvironmentUpdatePayload {
        deployAccessLevels = ListUtils.copy(deployAccessLevels);
        approvalRules = ListUtils.copy(approvalRules);
    }
}
