package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceWorkItemsListNamespacesWorkItemsNotesFilter(
        @Nullable GitLabInstanceWorkItemsListNamespacesWorkItemsNotesOrderBy orderBy,
        @Nullable GitLabInstanceWorkItemsListNamespacesWorkItemsNotesSort sort,
        @Nullable GitLabInstanceWorkItemsListNamespacesWorkItemsNotesActivityFilter activityFilter,
        @Nullable String cursor) {
    public GitLabInstanceWorkItemsListNamespacesWorkItemsNotesFilter {
        requireMaxLength(cursor, 1024, "cursor");
    }

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsNotesFilter empty() {
        return GitLabInstanceWorkItemsListNamespacesWorkItemsNotesFilterBuilder.builder()
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("order_by", orderBy, GitLabInstanceWorkItemsListNamespacesWorkItemsNotesOrderBy::value)
                .value("sort", sort, GitLabInstanceWorkItemsListNamespacesWorkItemsNotesSort::value)
                .value(
                        "activity_filter",
                        activityFilter,
                        GitLabInstanceWorkItemsListNamespacesWorkItemsNotesActivityFilter::value)
                .text("cursor", cursor)
                .build();
    }
}
