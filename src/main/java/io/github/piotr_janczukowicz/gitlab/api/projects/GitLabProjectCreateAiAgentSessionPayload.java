package io.github.piotr_janczukowicz.gitlab.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectCreateAiAgentSessionPayload(
        GitLabProjectCreateAiAgentSessionAgentType agentType,
        long agentIdentityId,
        GitLabProjectCreateAiAgentSessionSyncType syncType,
        @Nullable String goal,
        @Nullable Instant startedAt,
        @Nullable String idempotencyKey,
        @Nullable String workflowDefinition,
        @Nullable String glabVersion,
        @Nullable String agentVersion,
        @Nullable String parentIdempotencyKey) {
    public GitLabProjectCreateAiAgentSessionPayload {
        requireNonNull(agentType, "agentType");
        requireNonNull(syncType, "syncType");
        requireMinLength(goal, 1, "goal");
        requireMaxLength(requireMinLength(idempotencyKey, 1, "idempotencyKey"), 255, "idempotencyKey");
        requireMinLength(workflowDefinition, 1, "workflowDefinition");
        requireMaxLength(requireMinLength(glabVersion, 1, "glabVersion"), 255, "glabVersion");
        requireMaxLength(requireMinLength(agentVersion, 1, "agentVersion"), 255, "agentVersion");
        requireMaxLength(
                requireMinLength(parentIdempotencyKey, 1, "parentIdempotencyKey"), 255, "parentIdempotencyKey");
    }
}
