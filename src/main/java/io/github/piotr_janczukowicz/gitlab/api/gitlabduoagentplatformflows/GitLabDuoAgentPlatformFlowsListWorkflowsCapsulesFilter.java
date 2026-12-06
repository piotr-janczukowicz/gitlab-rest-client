package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDuoAgentPlatformFlowsListWorkflowsCapsulesFilter(
        @Nullable String threadTs) {
    public GitLabDuoAgentPlatformFlowsListWorkflowsCapsulesFilter {
        requireMaxLength(threadTs, 255, "threadTs");
    }

    public static GitLabDuoAgentPlatformFlowsListWorkflowsCapsulesFilter empty() {
        return GitLabDuoAgentPlatformFlowsListWorkflowsCapsulesFilterBuilder.builder()
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("thread_ts", threadTs).build();
    }
}
