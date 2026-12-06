package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointsByThreadTsFilterBuilder {

    private String threadTs;
    private Boolean acceptCompressed;

    private GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointsByThreadTsFilterBuilder() {}

    public static GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointsByThreadTsFilterBuilder builder() {
        return new GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointsByThreadTsFilterBuilder();
    }

    public static GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointsByThreadTsFilterBuilder builder(final GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointsByThreadTsFilter from) {
        return new GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointsByThreadTsFilterBuilder()
                .threadTs(from.threadTs())
                .acceptCompressed(from.acceptCompressed());
    }

    public GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointsByThreadTsFilterBuilder threadTs(final String threadTs) {
        this.threadTs = threadTs;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointsByThreadTsFilterBuilder acceptCompressed(final Boolean acceptCompressed) {
        this.acceptCompressed = acceptCompressed;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointsByThreadTsFilter build() {
        return new GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointsByThreadTsFilter(threadTs, acceptCompressed);
    }
}
