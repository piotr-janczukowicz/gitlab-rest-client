package io.github.piotr_janczukowicz.gitlab.api.releases;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectReleasesListFilter(
        @Nullable GitLabProjectReleasesListOrderBy orderBy,
        @Nullable GitLabProjectReleasesListSort sort,
        @Nullable Boolean includeHtmlDescription,
        @Nullable Instant updatedBefore,
        @Nullable Instant updatedAfter) {
    public static GitLabProjectReleasesListFilter empty() {
        return GitLabProjectReleasesListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("order_by", orderBy, GitLabProjectReleasesListOrderBy::value)
                .value("sort", sort, GitLabProjectReleasesListSort::value)
                .value("include_html_description", includeHtmlDescription)
                .value("updated_before", updatedBefore)
                .value("updated_after", updatedAfter)
                .build();
    }
}
