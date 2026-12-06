package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoAgentPlatformFlowsCallWsFilterBuilder {

    private String workflowId;
    private String environment;

    private GitLabDuoAgentPlatformFlowsCallWsFilterBuilder() {}

    public static GitLabDuoAgentPlatformFlowsCallWsFilterBuilder builder() {
        return new GitLabDuoAgentPlatformFlowsCallWsFilterBuilder();
    }

    public static GitLabDuoAgentPlatformFlowsCallWsFilterBuilder builder(final GitLabDuoAgentPlatformFlowsCallWsFilter from) {
        return new GitLabDuoAgentPlatformFlowsCallWsFilterBuilder()
                .workflowId(from.workflowId())
                .environment(from.environment());
    }

    public GitLabDuoAgentPlatformFlowsCallWsFilterBuilder workflowId(final String workflowId) {
        this.workflowId = workflowId;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCallWsFilterBuilder environment(final String environment) {
        this.environment = environment;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCallWsFilter build() {
        return new GitLabDuoAgentPlatformFlowsCallWsFilter(workflowId, environment);
    }
}
