package io.github.piotr_janczukowicz.gitlab.api.protectedenvironments;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectProtectedEnvironmentUpdatePayload(
        @Deprecated @Nullable Integer requiredApprovalCount,
        @Nullable List<GitLabProjectProtectedEnvironmentUpdateDeployAccessLevel> deployAccessLevels,
        @Nullable List<GitLabProjectProtectedEnvironmentUpdateApprovalRule> approvalRules) {
    public GitLabProjectProtectedEnvironmentUpdatePayload {
        deployAccessLevels = ListUtils.copy(deployAccessLevels);
        approvalRules = ListUtils.copy(approvalRules);
    }
}
