package io.github.piotr_janczukowicz.gitlab.api.jobs;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectJobsListPipelinesJobsFilter(
        @Nullable Boolean includeRetried, @Nullable List<String> scope) {

    public GitLabProjectJobsListPipelinesJobsFilter {
        scope = ListUtils.copy(scope);
    }

    public static GitLabProjectJobsListPipelinesJobsFilter empty() {
        return GitLabProjectJobsListPipelinesJobsFilterBuilder.builder().build();
    }

    public Map<String, List<String>> toQueryValues() {
        return QueryParameters.builder()
                .value("include_retried", includeRetried)
                .repeated("scope[]", scope)
                .buildValues();
    }
}
