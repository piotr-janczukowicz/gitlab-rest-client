package io.github.piotr_janczukowicz.gitlab.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectStatusComplianceExternalControlPayload(
        GitLabProjectStatusComplianceExternalControlStatus status) {
    public GitLabProjectStatusComplianceExternalControlPayload {
        requireNonNull(status, "status");
    }
}
