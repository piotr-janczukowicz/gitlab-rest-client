package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventPayload(
        List<GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEvent> events) {
    public GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventPayload {
        events = ListUtils.copyOf(requireSizeAtMost(events, 500, "events"), "events");
    }
}
