package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectMergeRequestsAddSpentTimePayload(String duration) {
    public GitLabProjectMergeRequestsAddSpentTimePayload {
        requireNonNull(duration, "duration");
    }
}
