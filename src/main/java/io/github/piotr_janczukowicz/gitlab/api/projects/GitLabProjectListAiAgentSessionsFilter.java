package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectListAiAgentSessionsFilter(
        @Nullable GitLabProjectListAiAgentSessionsAgentType agentType,
        @Nullable GitLabProjectListAiAgentSessionsStatus status,
        @Nullable Instant createdAfter,
        @Nullable Instant createdBefore) {
    public static GitLabProjectListAiAgentSessionsFilter empty() {
        return GitLabProjectListAiAgentSessionsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("agent_type", agentType, GitLabProjectListAiAgentSessionsAgentType::value)
                .value("status", status, GitLabProjectListAiAgentSessionsStatus::value)
                .value("created_after", createdAfter)
                .value("created_before", createdBefore)
                .build();
    }
}
