package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoAgentPlatformFlowsListWorkflowsCapsulesFilterBuilder {

    private String threadTs;

    private GitLabDuoAgentPlatformFlowsListWorkflowsCapsulesFilterBuilder() {}

    public static GitLabDuoAgentPlatformFlowsListWorkflowsCapsulesFilterBuilder builder() {
        return new GitLabDuoAgentPlatformFlowsListWorkflowsCapsulesFilterBuilder();
    }

    public static GitLabDuoAgentPlatformFlowsListWorkflowsCapsulesFilterBuilder builder(final GitLabDuoAgentPlatformFlowsListWorkflowsCapsulesFilter from) {
        return new GitLabDuoAgentPlatformFlowsListWorkflowsCapsulesFilterBuilder()
                .threadTs(from.threadTs());
    }

    public GitLabDuoAgentPlatformFlowsListWorkflowsCapsulesFilterBuilder threadTs(final String threadTs) {
        this.threadTs = threadTs;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsListWorkflowsCapsulesFilter build() {
        return new GitLabDuoAgentPlatformFlowsListWorkflowsCapsulesFilter(threadTs);
    }
}
