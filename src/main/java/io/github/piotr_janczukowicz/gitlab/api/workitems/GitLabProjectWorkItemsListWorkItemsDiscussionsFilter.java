package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectWorkItemsListWorkItemsDiscussionsFilter(
        @Nullable GitLabProjectWorkItemsListWorkItemsDiscussionsSort sort,
        @Nullable GitLabProjectWorkItemsListWorkItemsDiscussionsActivityFilter activityFilter,
        @Nullable String cursor) {
    public GitLabProjectWorkItemsListWorkItemsDiscussionsFilter {
        requireMaxLength(cursor, 1024, "cursor");
    }

    public static GitLabProjectWorkItemsListWorkItemsDiscussionsFilter empty() {
        return GitLabProjectWorkItemsListWorkItemsDiscussionsFilterBuilder.builder()
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("sort", sort, GitLabProjectWorkItemsListWorkItemsDiscussionsSort::value)
                .value(
                        "activity_filter",
                        activityFilter,
                        GitLabProjectWorkItemsListWorkItemsDiscussionsActivityFilter::value)
                .text("cursor", cursor)
                .build();
    }
}
