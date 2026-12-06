package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventPayloadBuilder {

    private List<GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEvent> events;

    private GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventPayloadBuilder() {}

    public static GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventPayloadBuilder builder() {
        return new GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventPayloadBuilder();
    }

    public static GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventPayloadBuilder builder(final GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventPayload from) {
        return new GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventPayloadBuilder()
                .events(from.events());
    }

    public GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventPayloadBuilder events(final List<GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEvent> events) {
        this.events = events;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventPayload build() {
        return new GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventPayload(events);
    }
}
