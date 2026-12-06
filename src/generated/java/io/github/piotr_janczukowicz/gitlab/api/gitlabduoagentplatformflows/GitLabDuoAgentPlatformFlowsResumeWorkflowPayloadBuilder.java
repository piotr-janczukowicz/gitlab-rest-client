package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoAgentPlatformFlowsResumeWorkflowPayloadBuilder {

    private boolean humanApproval;
    private String humanMessage;

    private GitLabDuoAgentPlatformFlowsResumeWorkflowPayloadBuilder() {}

    public static GitLabDuoAgentPlatformFlowsResumeWorkflowPayloadBuilder builder() {
        return new GitLabDuoAgentPlatformFlowsResumeWorkflowPayloadBuilder();
    }

    public static GitLabDuoAgentPlatformFlowsResumeWorkflowPayloadBuilder builder(final GitLabDuoAgentPlatformFlowsResumeWorkflowPayload from) {
        return new GitLabDuoAgentPlatformFlowsResumeWorkflowPayloadBuilder()
                .humanApproval(from.humanApproval())
                .humanMessage(from.humanMessage());
    }

    public GitLabDuoAgentPlatformFlowsResumeWorkflowPayloadBuilder humanApproval(final boolean humanApproval) {
        this.humanApproval = humanApproval;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsResumeWorkflowPayloadBuilder humanMessage(final String humanMessage) {
        this.humanMessage = humanMessage;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsResumeWorkflowPayload build() {
        return new GitLabDuoAgentPlatformFlowsResumeWorkflowPayload(humanApproval, humanMessage);
    }
}
