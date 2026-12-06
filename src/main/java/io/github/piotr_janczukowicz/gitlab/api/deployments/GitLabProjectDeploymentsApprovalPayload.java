package io.github.piotr_janczukowicz.gitlab.api.deployments;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectDeploymentsApprovalPayload(
        GitLabProjectDeploymentsApprovalStatus status,
        @Nullable String comment,
        @Nullable String representedAs) {
    public GitLabProjectDeploymentsApprovalPayload {
        requireNonNull(status, "status");
    }
}
