package io.github.piotr_janczukowicz.gitlab.api.pipelineschedules;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectPipelineSchedulesListFilter(
        @Nullable GitLabProjectPipelineSchedulesListScope scope) {
    public static GitLabProjectPipelineSchedulesListFilter empty() {
        return GitLabProjectPipelineSchedulesListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("scope", scope, GitLabProjectPipelineSchedulesListScope::value)
                .build();
    }
}
