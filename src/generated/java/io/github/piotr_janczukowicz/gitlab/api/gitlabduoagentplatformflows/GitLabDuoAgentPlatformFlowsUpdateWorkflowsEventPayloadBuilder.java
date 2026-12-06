package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoAgentPlatformFlowsUpdateWorkflowsEventPayloadBuilder {

    private GitLabDuoAgentPlatformFlowsUpdateWorkflowsEventStatus eventStatus;

    private GitLabDuoAgentPlatformFlowsUpdateWorkflowsEventPayloadBuilder() {}

    public static GitLabDuoAgentPlatformFlowsUpdateWorkflowsEventPayloadBuilder builder() {
        return new GitLabDuoAgentPlatformFlowsUpdateWorkflowsEventPayloadBuilder();
    }

    public static GitLabDuoAgentPlatformFlowsUpdateWorkflowsEventPayloadBuilder builder(final GitLabDuoAgentPlatformFlowsUpdateWorkflowsEventPayload from) {
        return new GitLabDuoAgentPlatformFlowsUpdateWorkflowsEventPayloadBuilder()
                .eventStatus(from.eventStatus());
    }

    public GitLabDuoAgentPlatformFlowsUpdateWorkflowsEventPayloadBuilder eventStatus(final GitLabDuoAgentPlatformFlowsUpdateWorkflowsEventStatus eventStatus) {
        this.eventStatus = eventStatus;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsUpdateWorkflowsEventPayload build() {
        return new GitLabDuoAgentPlatformFlowsUpdateWorkflowsEventPayload(eventStatus);
    }
}
