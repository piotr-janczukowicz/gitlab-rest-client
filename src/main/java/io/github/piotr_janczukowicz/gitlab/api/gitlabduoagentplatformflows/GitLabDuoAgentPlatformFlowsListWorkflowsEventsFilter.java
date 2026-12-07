package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDuoAgentPlatformFlowsListWorkflowsEventsFilter(
        @Nullable GitLabDuoAgentPlatformFlowsListWorkflowsEventType eventType) {
    public static GitLabDuoAgentPlatformFlowsListWorkflowsEventsFilter empty() {
        return GitLabDuoAgentPlatformFlowsListWorkflowsEventsFilterBuilder.builder()
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("event_type", eventType, GitLabDuoAgentPlatformFlowsListWorkflowsEventType::value)
                .build();
    }
}
