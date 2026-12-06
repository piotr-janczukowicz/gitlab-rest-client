package io.github.piotr_janczukowicz.gitlab.api.notes;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectNotesListRequestsNotesFilter(
        @Nullable GitLabProjectNotesListRequestsNotesOrderBy orderBy,
        @Nullable GitLabProjectNotesListRequestsNotesSort sort,
        @Nullable GitLabProjectNotesListRequestsNotesActivityFilter activityFilter) {
    public static GitLabProjectNotesListRequestsNotesFilter empty() {
        return GitLabProjectNotesListRequestsNotesFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("order_by", orderBy, GitLabProjectNotesListRequestsNotesOrderBy::value)
                .value("sort", sort, GitLabProjectNotesListRequestsNotesSort::value)
                .value("activity_filter", activityFilter, GitLabProjectNotesListRequestsNotesActivityFilter::value)
                .build();
    }
}
