package io.github.piotr_janczukowicz.gitlab.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMatches;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.GitLabSchemaPatterns;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectCreateAiAgentAuditEvent(
        String eventName,
        String cloudEventId,
        Instant occurredAt,

        @Nullable Map<String, Object> details) {
    private static final String PARAM_CLOUD_EVENT_ID = "cloudEventId";

    public GitLabProjectCreateAiAgentAuditEvent {
        requireNonNull(eventName, "eventName");
        requireMinLength(eventName, 1, "eventName");
        requireNonNull(cloudEventId, PARAM_CLOUD_EVENT_ID);
        requireMatches(
                requireMinLength(cloudEventId, 1, PARAM_CLOUD_EVENT_ID),
                GitLabSchemaPatterns.UUID,
                PARAM_CLOUD_EVENT_ID);
        requireNonNull(occurredAt, "occurredAt");
        details = MapUtils.deepCopy(details);
    }
}
