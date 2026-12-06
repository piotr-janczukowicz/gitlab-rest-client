package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoAgentPlatformFlowsCreateWorkflowsEventPayloadBuilder {

    private GitLabDuoAgentPlatformFlowsCreateWorkflowsEventType eventType;
    private String message;
    private String correlationId;

    private GitLabDuoAgentPlatformFlowsCreateWorkflowsEventPayloadBuilder() {}

    public static GitLabDuoAgentPlatformFlowsCreateWorkflowsEventPayloadBuilder builder() {
        return new GitLabDuoAgentPlatformFlowsCreateWorkflowsEventPayloadBuilder();
    }

    public static GitLabDuoAgentPlatformFlowsCreateWorkflowsEventPayloadBuilder builder(final GitLabDuoAgentPlatformFlowsCreateWorkflowsEventPayload from) {
        return new GitLabDuoAgentPlatformFlowsCreateWorkflowsEventPayloadBuilder()
                .eventType(from.eventType())
                .message(from.message())
                .correlationId(from.correlationId());
    }

    public GitLabDuoAgentPlatformFlowsCreateWorkflowsEventPayloadBuilder eventType(final GitLabDuoAgentPlatformFlowsCreateWorkflowsEventType eventType) {
        this.eventType = eventType;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateWorkflowsEventPayloadBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateWorkflowsEventPayloadBuilder correlationId(final String correlationId) {
        this.correlationId = correlationId;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateWorkflowsEventPayload build() {
        return new GitLabDuoAgentPlatformFlowsCreateWorkflowsEventPayload(eventType, message, correlationId);
    }
}
