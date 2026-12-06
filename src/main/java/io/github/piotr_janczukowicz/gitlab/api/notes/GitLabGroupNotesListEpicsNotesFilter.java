package io.github.piotr_janczukowicz.gitlab.api.notes;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupNotesListEpicsNotesFilter(
        @Nullable GitLabGroupNotesListEpicsNotesOrderBy orderBy,
        @Nullable GitLabGroupNotesListEpicsNotesSort sort,
        @Nullable GitLabGroupNotesListEpicsNotesActivityFilter activityFilter) {
    public static GitLabGroupNotesListEpicsNotesFilter empty() {
        return GitLabGroupNotesListEpicsNotesFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("order_by", orderBy, GitLabGroupNotesListEpicsNotesOrderBy::value)
                .value("sort", sort, GitLabGroupNotesListEpicsNotesSort::value)
                .value("activity_filter", activityFilter, GitLabGroupNotesListEpicsNotesActivityFilter::value)
                .build();
    }
}
