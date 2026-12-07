package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectWorkItemsListWorkItemsNotesFilter(
        @Nullable GitLabProjectWorkItemsListWorkItemsNotesOrderBy orderBy,
        @Nullable GitLabProjectWorkItemsListWorkItemsNotesSort sort,
        @Nullable GitLabProjectWorkItemsListWorkItemsNotesActivityFilter activityFilter,
        @Nullable String cursor) {
    public GitLabProjectWorkItemsListWorkItemsNotesFilter {
        requireMaxLength(cursor, 1024, "cursor");
    }

    public static GitLabProjectWorkItemsListWorkItemsNotesFilter empty() {
        return GitLabProjectWorkItemsListWorkItemsNotesFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("order_by", orderBy, GitLabProjectWorkItemsListWorkItemsNotesOrderBy::value)
                .value("sort", sort, GitLabProjectWorkItemsListWorkItemsNotesSort::value)
                .value("activity_filter", activityFilter, GitLabProjectWorkItemsListWorkItemsNotesActivityFilter::value)
                .text("cursor", cursor)
                .build();
    }
}
