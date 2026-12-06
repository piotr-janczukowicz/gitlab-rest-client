package io.github.piotr_janczukowicz.gitlab.api.todos;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabTodosListFilter(
        @Nullable GitLabTodosListAction action,
        @Nullable Long authorId,
        @Nullable Long projectId,
        @Nullable Long groupId,
        @Nullable GitLabTodosListState state,
        @Nullable GitLabTodosListType type) {
    public static GitLabTodosListFilter empty() {
        return GitLabTodosListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("action", action, GitLabTodosListAction::value)
                .value("author_id", authorId)
                .value("project_id", projectId)
                .value("group_id", groupId)
                .value("state", state, GitLabTodosListState::value)
                .value("type", type, GitLabTodosListType::value)
                .build();
    }
}
