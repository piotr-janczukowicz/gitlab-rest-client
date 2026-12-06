package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilterBuilder {

    private Boolean acceptCompressed;
    private String checkpointNs;
    private List<String> channels;

    private GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilterBuilder() {}

    public static GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilterBuilder builder() {
        return new GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilterBuilder();
    }

    public static GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilterBuilder builder(final GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilter from) {
        return new GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilterBuilder()
                .acceptCompressed(from.acceptCompressed())
                .checkpointNs(from.checkpointNs())
                .channels(from.channels());
    }

    public GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilterBuilder acceptCompressed(final Boolean acceptCompressed) {
        this.acceptCompressed = acceptCompressed;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilterBuilder checkpointNs(final String checkpointNs) {
        this.checkpointNs = checkpointNs;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilterBuilder channels(final List<String> channels) {
        this.channels = channels;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilter build() {
        return new GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilter(acceptCompressed, checkpointNs, channels);
    }
}
