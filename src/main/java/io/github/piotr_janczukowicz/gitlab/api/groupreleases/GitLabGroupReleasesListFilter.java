package io.github.piotr_janczukowicz.gitlab.api.groupreleases;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupReleasesListFilter(
        @Nullable GitLabGroupReleasesListSort sort,
        @Nullable Boolean simple) {
    public static GitLabGroupReleasesListFilter empty() {
        return GitLabGroupReleasesListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("sort", sort, GitLabGroupReleasesListSort::value)
                .value("simple", simple)
                .build();
    }
}
