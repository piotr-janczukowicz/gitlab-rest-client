package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDuoAgentPlatformFlowsCreateCodeReviewAddCommentPayload(
        String projectId,
        long mergeRequestIid,
        String reviewOutput,
        @Nullable Long workflowId) {
    public GitLabDuoAgentPlatformFlowsCreateCodeReviewAddCommentPayload {
        requireNonNull(projectId, "projectId");
        requireNonNull(reviewOutput, "reviewOutput");
    }
}
