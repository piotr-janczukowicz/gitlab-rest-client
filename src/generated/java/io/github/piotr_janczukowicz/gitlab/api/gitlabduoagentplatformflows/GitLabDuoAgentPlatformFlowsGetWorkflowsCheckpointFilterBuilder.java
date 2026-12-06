package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointFilterBuilder {

    private Boolean acceptCompressed;

    private GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointFilterBuilder() {}

    public static GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointFilterBuilder builder() {
        return new GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointFilterBuilder();
    }

    public static GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointFilterBuilder builder(final GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointFilter from) {
        return new GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointFilterBuilder()
                .acceptCompressed(from.acceptCompressed());
    }

    public GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointFilterBuilder acceptCompressed(final Boolean acceptCompressed) {
        this.acceptCompressed = acceptCompressed;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointFilter build() {
        return new GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointFilter(acceptCompressed);
    }
}
