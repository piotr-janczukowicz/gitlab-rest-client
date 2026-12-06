package io.github.piotr_janczukowicz.gitlab.api.jobs;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabJobStatus;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectJobsListJobsFilter(
        @Nullable List<GitLabJobStatus> scope, @Nullable String ref) {
    public GitLabProjectJobsListJobsFilter {
        scope = ListUtils.copy(scope);
    }

    public static GitLabProjectJobsListJobsFilter empty() {
        return GitLabProjectJobsListJobsFilterBuilder.builder().build();
    }

    public Map<String, List<String>> toQueryValues() {
        return QueryParameters.builder()
                .repeated("scope[]", scope, GitLabJobStatus::value)
                .text("ref", ref)
                .buildValues();
    }
}
