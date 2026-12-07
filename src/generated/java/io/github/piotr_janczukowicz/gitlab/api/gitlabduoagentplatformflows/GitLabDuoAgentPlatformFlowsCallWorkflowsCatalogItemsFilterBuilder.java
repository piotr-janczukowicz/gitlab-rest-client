package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsFilterBuilder {

    private GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsRequestedSchema requestedSchema;
    private Boolean workspaceAgents;

    private GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsFilterBuilder() {}

    public static GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsFilterBuilder builder() {
        return new GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsFilterBuilder();
    }

    public static GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsFilterBuilder builder(final GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsFilter from) {
        return new GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsFilterBuilder()
                .requestedSchema(from.requestedSchema())
                .workspaceAgents(from.workspaceAgents());
    }

    public GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsFilterBuilder requestedSchema(final GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsRequestedSchema requestedSchema) {
        this.requestedSchema = requestedSchema;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsFilterBuilder workspaceAgents(final Boolean workspaceAgents) {
        this.workspaceAgents = workspaceAgents;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsFilter build() {
        return new GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsFilter(requestedSchema, workspaceAgents);
    }
}
