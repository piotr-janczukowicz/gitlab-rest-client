package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoAgentPlatformFlowsCallListToolsFilterBuilder {

    private String workflowDefinition;

    private GitLabDuoAgentPlatformFlowsCallListToolsFilterBuilder() {}

    public static GitLabDuoAgentPlatformFlowsCallListToolsFilterBuilder builder() {
        return new GitLabDuoAgentPlatformFlowsCallListToolsFilterBuilder();
    }

    public static GitLabDuoAgentPlatformFlowsCallListToolsFilterBuilder builder(final GitLabDuoAgentPlatformFlowsCallListToolsFilter from) {
        return new GitLabDuoAgentPlatformFlowsCallListToolsFilterBuilder()
                .workflowDefinition(from.workflowDefinition());
    }

    public GitLabDuoAgentPlatformFlowsCallListToolsFilterBuilder workflowDefinition(final String workflowDefinition) {
        this.workflowDefinition = workflowDefinition;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCallListToolsFilter build() {
        return new GitLabDuoAgentPlatformFlowsCallListToolsFilter(workflowDefinition);
    }
}
