package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabUserContributedProjectsListFilter(
        @Nullable GitLabUserContributedProjectsListOrderBy orderBy,
        @Nullable GitLabUserContributedProjectsListSort sort,
        @Nullable Boolean simple) {
    public static GitLabUserContributedProjectsListFilter empty() {
        return GitLabUserContributedProjectsListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("order_by", orderBy, GitLabUserContributedProjectsListOrderBy::value)
                .value("sort", sort, GitLabUserContributedProjectsListSort::value)
                .value("simple", simple)
                .build();
    }
}
