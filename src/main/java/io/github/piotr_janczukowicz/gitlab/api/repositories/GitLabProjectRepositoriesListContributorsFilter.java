package io.github.piotr_janczukowicz.gitlab.api.repositories;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectRepositoriesListContributorsFilter(
        @Nullable String ref,
        @Nullable GitLabProjectRepositoriesListContributorsOrderBy orderBy,
        @Nullable GitLabProjectRepositoriesListContributorsSort sort) {
    public static GitLabProjectRepositoriesListContributorsFilter empty() {
        return GitLabProjectRepositoriesListContributorsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("ref", ref)
                .value("order_by", orderBy, GitLabProjectRepositoriesListContributorsOrderBy::value)
                .value("sort", sort, GitLabProjectRepositoriesListContributorsSort::value)
                .build();
    }
}
