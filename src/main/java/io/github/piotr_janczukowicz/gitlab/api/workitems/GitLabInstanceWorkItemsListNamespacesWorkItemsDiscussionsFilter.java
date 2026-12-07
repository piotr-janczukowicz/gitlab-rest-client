package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsFilter(
        @Nullable GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsSort sort,
        @Nullable GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsActivityFilter activityFilter,
        @Nullable String cursor) {
    public GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsFilter {
        requireMaxLength(cursor, 1024, "cursor");
    }

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsFilter empty() {
        return GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsFilterBuilder.builder()
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("sort", sort, GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsSort::value)
                .value(
                        "activity_filter",
                        activityFilter,
                        GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsActivityFilter::value)
                .text("cursor", cursor)
                .build();
    }
}
