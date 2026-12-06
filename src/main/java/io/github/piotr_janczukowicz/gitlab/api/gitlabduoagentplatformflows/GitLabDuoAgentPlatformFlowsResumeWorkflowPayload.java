package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDuoAgentPlatformFlowsResumeWorkflowPayload(
        boolean humanApproval, @Nullable String humanMessage) {
    public GitLabDuoAgentPlatformFlowsResumeWorkflowPayload {
        requireMaxLength(humanMessage, 2000, "humanMessage");
    }
}
