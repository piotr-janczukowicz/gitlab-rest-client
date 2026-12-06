package io.github.piotr_janczukowicz.gitlab.api.deployments;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiJob;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabDeploymentStatus;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabEnvironmentBasic;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDeploymentExtended(
        @Nullable Long id,
        @Nullable Long iid,
        @Nullable String ref,
        @Nullable String sha,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable GitLabUserBasic user,
        @Nullable GitLabEnvironmentBasic environment,
        @Nullable GitLabCiJob deployable,
        @Nullable GitLabDeploymentStatus status,
        @Nullable Integer pendingApprovalCount,
        @Nullable List<GitLabDeploymentApproval> approvals,
        @Nullable GitLabDeploymentApprovalSummary approvalSummary) {}
