package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupWorkItemsListWorkItemsNotesFilter(
        @Nullable GitLabGroupWorkItemsListWorkItemsNotesOrderBy orderBy,
        @Nullable GitLabGroupWorkItemsListWorkItemsNotesSort sort,
        @Nullable GitLabGroupWorkItemsListWorkItemsNotesActivityFilter activityFilter,
        @Nullable String cursor) {
    public GitLabGroupWorkItemsListWorkItemsNotesFilter {
        requireMaxLength(cursor, 1024, "cursor");
    }

    public static GitLabGroupWorkItemsListWorkItemsNotesFilter empty() {
        return GitLabGroupWorkItemsListWorkItemsNotesFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("order_by", orderBy, GitLabGroupWorkItemsListWorkItemsNotesOrderBy::value)
                .value("sort", sort, GitLabGroupWorkItemsListWorkItemsNotesSort::value)
                .value("activity_filter", activityFilter, GitLabGroupWorkItemsListWorkItemsNotesActivityFilter::value)
                .text("cursor", cursor)
                .build();
    }
}
