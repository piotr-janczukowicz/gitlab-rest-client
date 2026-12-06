package io.github.piotr_janczukowicz.gitlab.api.protectedenvironments;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectProtectedEnvironmentCreatePayload(
        String name,
        @Deprecated @Nullable Integer requiredApprovalCount,
        List<GitLabProjectProtectedEnvironmentCreateDeployAccessLevel> deployAccessLevels,
        @Nullable List<GitLabProjectProtectedEnvironmentCreateApprovalRule> approvalRules) {
    public GitLabProjectProtectedEnvironmentCreatePayload {
        requireNonNull(name, "name");
        deployAccessLevels = ListUtils.copyOf(deployAccessLevels, "deployAccessLevels");
        approvalRules = ListUtils.copy(approvalRules);
    }
}
