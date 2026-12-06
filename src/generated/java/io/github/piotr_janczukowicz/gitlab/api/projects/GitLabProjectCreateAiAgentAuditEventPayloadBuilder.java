package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectCreateAiAgentAuditEventPayloadBuilder {

    private long sessionId;
    private List<GitLabProjectCreateAiAgentAuditEvent> events;

    private GitLabProjectCreateAiAgentAuditEventPayloadBuilder() {}

    public static GitLabProjectCreateAiAgentAuditEventPayloadBuilder builder() {
        return new GitLabProjectCreateAiAgentAuditEventPayloadBuilder();
    }

    public static GitLabProjectCreateAiAgentAuditEventPayloadBuilder builder(final GitLabProjectCreateAiAgentAuditEventPayload from) {
        return new GitLabProjectCreateAiAgentAuditEventPayloadBuilder()
                .sessionId(from.sessionId())
                .events(from.events());
    }

    public GitLabProjectCreateAiAgentAuditEventPayloadBuilder sessionId(final long sessionId) {
        this.sessionId = sessionId;
        return this;
    }

    public GitLabProjectCreateAiAgentAuditEventPayloadBuilder events(final List<GitLabProjectCreateAiAgentAuditEvent> events) {
        this.events = events;
        return this;
    }

    public GitLabProjectCreateAiAgentAuditEventPayload build() {
        return new GitLabProjectCreateAiAgentAuditEventPayload(sessionId, events);
    }
}
