package io.github.piotr_janczukowicz.gitlab.api.projectvulnerabilities;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectVulnerabilitiesListNotesFilter(
        @Nullable GitLabProjectVulnerabilitiesListNotesOrderBy orderBy,
        @Nullable GitLabProjectVulnerabilitiesListNotesSort sort,
        @Nullable GitLabProjectVulnerabilitiesListNotesActivityFilter activityFilter) {
    public static GitLabProjectVulnerabilitiesListNotesFilter empty() {
        return GitLabProjectVulnerabilitiesListNotesFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("order_by", orderBy, GitLabProjectVulnerabilitiesListNotesOrderBy::value)
                .value("sort", sort, GitLabProjectVulnerabilitiesListNotesSort::value)
                .value("activity_filter", activityFilter, GitLabProjectVulnerabilitiesListNotesActivityFilter::value)
                .build();
    }
}
