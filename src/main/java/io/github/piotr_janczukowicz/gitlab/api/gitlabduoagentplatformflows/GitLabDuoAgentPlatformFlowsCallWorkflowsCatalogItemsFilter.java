package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsFilter(
        @Nullable GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsRequestedSchema requestedSchema,
        @Nullable Boolean workspaceAgents) {
    public static GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsFilter empty() {
        return GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsFilterBuilder.builder()
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value(
                        "requested_schema",
                        requestedSchema,
                        GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsRequestedSchema::value)
                .value("workspace_agents", workspaceAgents)
                .build();
    }
}
