package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectMergeRequestsCreateStatusCheckResponsePayload(
        long externalStatusCheckId, String sha, GitLabProjectMergeRequestsCreateStatusCheckResponseStatus status) {
    public GitLabProjectMergeRequestsCreateStatusCheckResponsePayload {
        requireNonNull(sha, "sha");
        requireNonNull(status, "status");
    }
}
