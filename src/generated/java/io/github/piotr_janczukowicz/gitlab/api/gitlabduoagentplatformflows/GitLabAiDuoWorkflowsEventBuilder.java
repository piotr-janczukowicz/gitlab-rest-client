package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiDuoWorkflowsEventBuilder {

    private Long id;
    private String correlationId;
    private String eventType;
    private String eventStatus;
    private String message;

    private GitLabAiDuoWorkflowsEventBuilder() {}

    public static GitLabAiDuoWorkflowsEventBuilder builder() {
        return new GitLabAiDuoWorkflowsEventBuilder();
    }

    public static GitLabAiDuoWorkflowsEventBuilder builder(final GitLabAiDuoWorkflowsEvent from) {
        return new GitLabAiDuoWorkflowsEventBuilder()
                .id(from.id())
                .correlationId(from.correlationId())
                .eventType(from.eventType())
                .eventStatus(from.eventStatus())
                .message(from.message());
    }

    public GitLabAiDuoWorkflowsEventBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabAiDuoWorkflowsEventBuilder correlationId(final String correlationId) {
        this.correlationId = correlationId;
        return this;
    }

    public GitLabAiDuoWorkflowsEventBuilder eventType(final String eventType) {
        this.eventType = eventType;
        return this;
    }

    public GitLabAiDuoWorkflowsEventBuilder eventStatus(final String eventStatus) {
        this.eventStatus = eventStatus;
        return this;
    }

    public GitLabAiDuoWorkflowsEventBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitLabAiDuoWorkflowsEvent build() {
        return new GitLabAiDuoWorkflowsEvent(id, correlationId, eventType, eventStatus, message);
    }
}
