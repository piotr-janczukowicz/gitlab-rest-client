package io.github.piotr_janczukowicz.gitlab.api.deployments;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectDeploymentsCreatePayload(
        String environment, String sha, String ref, boolean tag, GitLabDeploymentWriteStatus status) {
    public GitLabProjectDeploymentsCreatePayload {
        requireNonNull(environment, "environment");
        requireMinLength(environment, 1, "environment");
        requireNonNull(sha, "sha");
        requireMinLength(sha, 1, "sha");
        requireNonNull(ref, "ref");
        requireMinLength(ref, 1, "ref");
        requireNonNull(status, "status");
    }
}
