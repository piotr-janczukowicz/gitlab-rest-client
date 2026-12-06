package io.github.piotr_janczukowicz.gitlab.api.deployments;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProtectedEnvironmentsApprovalRuleForSummary(
        @Nullable Long id,
        @Nullable Long userId,
        @Nullable Long groupId,
        @Nullable Integer accessLevel,
        @Nullable String accessLevelDescription,
        @Nullable Integer requiredApprovals,
        @Nullable Integer groupInheritanceType,
        @Nullable List<GitLabDeploymentApproval> deploymentApprovals) {}
