package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupWorkItemsListWorkItemsDiscussionsFilter(
        @Nullable GitLabGroupWorkItemsListWorkItemsDiscussionsSort sort,
        @Nullable GitLabGroupWorkItemsListWorkItemsDiscussionsActivityFilter activityFilter,
        @Nullable String cursor) {
    public GitLabGroupWorkItemsListWorkItemsDiscussionsFilter {
        requireMaxLength(cursor, 1024, "cursor");
    }

    public static GitLabGroupWorkItemsListWorkItemsDiscussionsFilter empty() {
        return GitLabGroupWorkItemsListWorkItemsDiscussionsFilterBuilder.builder()
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("sort", sort, GitLabGroupWorkItemsListWorkItemsDiscussionsSort::value)
                .value(
                        "activity_filter",
                        activityFilter,
                        GitLabGroupWorkItemsListWorkItemsDiscussionsActivityFilter::value)
                .text("cursor", cursor)
                .build();
    }
}
