package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDuoAgentPlatformFlowsGetWorkflowsTraceJsonlFilter(
        @Nullable Boolean full, @Nullable String thread) {
    public static GitLabDuoAgentPlatformFlowsGetWorkflowsTraceJsonlFilter empty() {
        return GitLabDuoAgentPlatformFlowsGetWorkflowsTraceJsonlFilterBuilder.builder()
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("full", full)
                .text("thread", thread)
                .build();
    }
}
