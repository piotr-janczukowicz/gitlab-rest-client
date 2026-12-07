package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoAgentPlatformFlowsListWorkflowsEventsFilterBuilder {

    private GitLabDuoAgentPlatformFlowsListWorkflowsEventType eventType;

    private GitLabDuoAgentPlatformFlowsListWorkflowsEventsFilterBuilder() {}

    public static GitLabDuoAgentPlatformFlowsListWorkflowsEventsFilterBuilder builder() {
        return new GitLabDuoAgentPlatformFlowsListWorkflowsEventsFilterBuilder();
    }

    public static GitLabDuoAgentPlatformFlowsListWorkflowsEventsFilterBuilder builder(final GitLabDuoAgentPlatformFlowsListWorkflowsEventsFilter from) {
        return new GitLabDuoAgentPlatformFlowsListWorkflowsEventsFilterBuilder()
                .eventType(from.eventType());
    }

    public GitLabDuoAgentPlatformFlowsListWorkflowsEventsFilterBuilder eventType(final GitLabDuoAgentPlatformFlowsListWorkflowsEventType eventType) {
        this.eventType = eventType;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsListWorkflowsEventsFilter build() {
        return new GitLabDuoAgentPlatformFlowsListWorkflowsEventsFilter(eventType);
    }
}
