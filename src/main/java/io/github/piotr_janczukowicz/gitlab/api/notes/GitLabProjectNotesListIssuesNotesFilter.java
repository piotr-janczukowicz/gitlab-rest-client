package io.github.piotr_janczukowicz.gitlab.api.notes;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectNotesListIssuesNotesFilter(
        @Nullable GitLabProjectNotesListIssuesNotesOrderBy orderBy,
        @Nullable GitLabProjectNotesListIssuesNotesSort sort,
        @Nullable GitLabProjectNotesListIssuesNotesActivityFilter activityFilter) {
    public static GitLabProjectNotesListIssuesNotesFilter empty() {
        return GitLabProjectNotesListIssuesNotesFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("order_by", orderBy, GitLabProjectNotesListIssuesNotesOrderBy::value)
                .value("sort", sort, GitLabProjectNotesListIssuesNotesSort::value)
                .value("activity_filter", activityFilter, GitLabProjectNotesListIssuesNotesActivityFilter::value)
                .build();
    }
}
