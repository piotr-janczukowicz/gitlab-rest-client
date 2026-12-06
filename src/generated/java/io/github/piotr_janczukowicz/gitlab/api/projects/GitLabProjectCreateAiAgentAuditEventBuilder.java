package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class GitLabProjectCreateAiAgentAuditEventBuilder {

    private String eventName;
    private String cloudEventId;
    private Instant occurredAt;
    private Map<String, Object> details;

    private GitLabProjectCreateAiAgentAuditEventBuilder() {}

    public static GitLabProjectCreateAiAgentAuditEventBuilder builder() {
        return new GitLabProjectCreateAiAgentAuditEventBuilder();
    }

    public static GitLabProjectCreateAiAgentAuditEventBuilder builder(final GitLabProjectCreateAiAgentAuditEvent from) {
        return new GitLabProjectCreateAiAgentAuditEventBuilder()
                .eventName(from.eventName())
                .cloudEventId(from.cloudEventId())
                .occurredAt(from.occurredAt())
                .details(from.details());
    }

    public GitLabProjectCreateAiAgentAuditEventBuilder eventName(final String eventName) {
        this.eventName = eventName;
        return this;
    }

    public GitLabProjectCreateAiAgentAuditEventBuilder cloudEventId(final String cloudEventId) {
        this.cloudEventId = cloudEventId;
        return this;
    }

    public GitLabProjectCreateAiAgentAuditEventBuilder occurredAt(final Instant occurredAt) {
        this.occurredAt = occurredAt;
        return this;
    }

    public GitLabProjectCreateAiAgentAuditEventBuilder details(final Map<String, Object> details) {
        this.details = details;
        return this;
    }

    public GitLabProjectCreateAiAgentAuditEvent build() {
        return new GitLabProjectCreateAiAgentAuditEvent(eventName, cloudEventId, occurredAt, details);
    }
}
