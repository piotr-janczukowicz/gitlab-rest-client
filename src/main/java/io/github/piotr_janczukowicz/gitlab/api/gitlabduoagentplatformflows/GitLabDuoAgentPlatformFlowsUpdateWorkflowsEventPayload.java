package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDuoAgentPlatformFlowsUpdateWorkflowsEventPayload(
        GitLabDuoAgentPlatformFlowsUpdateWorkflowsEventStatus eventStatus) {
    public GitLabDuoAgentPlatformFlowsUpdateWorkflowsEventPayload {
        requireNonNull(eventStatus, "eventStatus");
    }
}
