package io.github.piotr_janczukowicz.gitlab.api.deployments;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectDeploymentsUpdatePayload(GitLabDeploymentWriteStatus status) {
    public GitLabProjectDeploymentsUpdatePayload {
        requireNonNull(status, "status");
    }
}
