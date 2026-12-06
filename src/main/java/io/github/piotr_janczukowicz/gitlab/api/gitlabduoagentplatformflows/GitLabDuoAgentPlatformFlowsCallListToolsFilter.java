package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDuoAgentPlatformFlowsCallListToolsFilter(
        @Nullable String workflowDefinition) {
    public static GitLabDuoAgentPlatformFlowsCallListToolsFilter empty() {
        return GitLabDuoAgentPlatformFlowsCallListToolsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("workflow_definition", workflowDefinition)
                .build();
    }
}
