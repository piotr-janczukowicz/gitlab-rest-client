package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectPipelinesListTriggerJobsFilter(
        @Nullable List<String> scope) {
    public GitLabProjectPipelinesListTriggerJobsFilter {
        scope = ListUtils.copy(scope);
    }

    public static GitLabProjectPipelinesListTriggerJobsFilter empty() {
        return GitLabProjectPipelinesListTriggerJobsFilterBuilder.builder().build();
    }

    public Map<String, List<String>> toQueryValues() {
        return QueryParameters.builder().repeated("scope[]", scope).buildValues();
    }
}
