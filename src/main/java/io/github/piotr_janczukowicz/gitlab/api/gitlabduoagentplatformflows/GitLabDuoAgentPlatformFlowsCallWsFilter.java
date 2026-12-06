package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDuoAgentPlatformFlowsCallWsFilter(
        @Nullable String workflowId, @Nullable String environment) {
    public GitLabDuoAgentPlatformFlowsCallWsFilter {
        requireMaxLength(environment, 255, "environment");
    }

    public static GitLabDuoAgentPlatformFlowsCallWsFilter empty() {
        return GitLabDuoAgentPlatformFlowsCallWsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("workflow_id", workflowId)
                .text("environment", environment)
                .build();
    }
}
