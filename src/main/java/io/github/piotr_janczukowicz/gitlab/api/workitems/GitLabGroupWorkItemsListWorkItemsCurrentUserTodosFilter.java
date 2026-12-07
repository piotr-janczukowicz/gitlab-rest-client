package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupWorkItemsListWorkItemsCurrentUserTodosFilter(
        @Nullable GitLabGroupWorkItemsListWorkItemsCurrentUserTodosState state,
        @Nullable String cursor) {
    public GitLabGroupWorkItemsListWorkItemsCurrentUserTodosFilter {
        requireMaxLength(cursor, 1024, "cursor");
    }

    public static GitLabGroupWorkItemsListWorkItemsCurrentUserTodosFilter empty() {
        return GitLabGroupWorkItemsListWorkItemsCurrentUserTodosFilterBuilder.builder()
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("state", state, GitLabGroupWorkItemsListWorkItemsCurrentUserTodosState::value)
                .text("cursor", cursor)
                .build();
    }
}
