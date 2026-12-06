package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoAgentPlatformFlowsUpdateWorkflowPayloadBuilder {

    private String statusEvent;
    private String dropReason;

    private GitLabDuoAgentPlatformFlowsUpdateWorkflowPayloadBuilder() {}

    public static GitLabDuoAgentPlatformFlowsUpdateWorkflowPayloadBuilder builder() {
        return new GitLabDuoAgentPlatformFlowsUpdateWorkflowPayloadBuilder();
    }

    public static GitLabDuoAgentPlatformFlowsUpdateWorkflowPayloadBuilder builder(final GitLabDuoAgentPlatformFlowsUpdateWorkflowPayload from) {
        return new GitLabDuoAgentPlatformFlowsUpdateWorkflowPayloadBuilder()
                .statusEvent(from.statusEvent())
                .dropReason(from.dropReason());
    }

    public GitLabDuoAgentPlatformFlowsUpdateWorkflowPayloadBuilder statusEvent(final String statusEvent) {
        this.statusEvent = statusEvent;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsUpdateWorkflowPayloadBuilder dropReason(final String dropReason) {
        this.dropReason = dropReason;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsUpdateWorkflowPayload build() {
        return new GitLabDuoAgentPlatformFlowsUpdateWorkflowPayload(statusEvent, dropReason);
    }
}
