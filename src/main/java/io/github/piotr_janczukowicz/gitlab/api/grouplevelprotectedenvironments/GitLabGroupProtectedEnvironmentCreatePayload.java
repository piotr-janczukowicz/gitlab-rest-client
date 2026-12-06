package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedenvironments;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupProtectedEnvironmentCreatePayload(
        GitLabGroupProtectedEnvironmentCreateName name,
        @Deprecated @Nullable Integer requiredApprovalCount,
        List<GitLabGroupProtectedEnvironmentCreateDeployAccessLevel> deployAccessLevels,
        @Nullable List<GitLabGroupProtectedEnvironmentCreateApprovalRule> approvalRules) {
    public GitLabGroupProtectedEnvironmentCreatePayload {
        requireNonNull(name, "name");
        deployAccessLevels = ListUtils.copyOf(deployAccessLevels, "deployAccessLevels");
        approvalRules = ListUtils.copy(approvalRules);
    }
}
