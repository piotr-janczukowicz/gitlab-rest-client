package io.github.piotr_janczukowicz.gitlab.api.pipelineschedules;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabPipelineStatus;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectPipelineSchedulesListPipelinesFilter(
        @Nullable GitLabProjectPipelineSchedulesListPipelinesScope scope,
        @Nullable GitLabPipelineStatus status,
        @Nullable Instant updatedBefore,
        @Nullable Instant updatedAfter,
        @Nullable Instant createdBefore,
        @Nullable Instant createdAfter,
        @Nullable GitLabProjectPipelineSchedulesListPipelinesSort sort) {
    public static GitLabProjectPipelineSchedulesListPipelinesFilter empty() {
        return GitLabProjectPipelineSchedulesListPipelinesFilterBuilder.builder()
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("scope", scope, GitLabProjectPipelineSchedulesListPipelinesScope::value)
                .value("status", status, GitLabPipelineStatus::value)
                .value("updated_before", updatedBefore)
                .value("updated_after", updatedAfter)
                .value("created_before", createdBefore)
                .value("created_after", createdAfter)
                .value("sort", sort, GitLabProjectPipelineSchedulesListPipelinesSort::value)
                .build();
    }
}
