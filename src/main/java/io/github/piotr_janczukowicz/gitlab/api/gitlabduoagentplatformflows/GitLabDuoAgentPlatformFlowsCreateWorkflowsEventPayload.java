package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMatches;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.GitLabSchemaPatterns;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDuoAgentPlatformFlowsCreateWorkflowsEventPayload(
        GitLabDuoAgentPlatformFlowsCreateWorkflowsEventType eventType,
        String message,
        @Nullable String correlationId) {
    public GitLabDuoAgentPlatformFlowsCreateWorkflowsEventPayload {
        requireNonNull(eventType, "eventType");
        requireNonNull(message, "message");
        requireMatches(correlationId, GitLabSchemaPatterns.UUID, "correlationId");
    }
}
