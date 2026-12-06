package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoAgentPlatformFlowsDirectAccessPayloadBuilder {

    private String workflowDefinition;
    private String rootNamespaceId;
    private String projectId;

    private GitLabDuoAgentPlatformFlowsDirectAccessPayloadBuilder() {}

    public static GitLabDuoAgentPlatformFlowsDirectAccessPayloadBuilder builder() {
        return new GitLabDuoAgentPlatformFlowsDirectAccessPayloadBuilder();
    }

    public static GitLabDuoAgentPlatformFlowsDirectAccessPayloadBuilder builder(final GitLabDuoAgentPlatformFlowsDirectAccessPayload from) {
        return new GitLabDuoAgentPlatformFlowsDirectAccessPayloadBuilder()
                .workflowDefinition(from.workflowDefinition())
                .rootNamespaceId(from.rootNamespaceId())
                .projectId(from.projectId());
    }

    public GitLabDuoAgentPlatformFlowsDirectAccessPayloadBuilder workflowDefinition(final String workflowDefinition) {
        this.workflowDefinition = workflowDefinition;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsDirectAccessPayloadBuilder rootNamespaceId(final String rootNamespaceId) {
        this.rootNamespaceId = rootNamespaceId;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsDirectAccessPayloadBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsDirectAccessPayload build() {
        return new GitLabDuoAgentPlatformFlowsDirectAccessPayload(workflowDefinition, rootNamespaceId, projectId);
    }
}
