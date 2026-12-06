package io.github.piotr_janczukowicz.gitlab.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectCreateAiAgentAuditEventPayload(
        long sessionId, List<GitLabProjectCreateAiAgentAuditEvent> events) {
    public GitLabProjectCreateAiAgentAuditEventPayload {
        events = ListUtils.copyOf(requireSizeAtMost(events, 500, "events"), "events");
    }
}
