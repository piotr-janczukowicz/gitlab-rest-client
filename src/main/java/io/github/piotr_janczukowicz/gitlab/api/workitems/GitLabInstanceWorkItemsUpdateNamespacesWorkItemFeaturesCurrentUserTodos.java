package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCurrentUserTodos(
        GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCurrentUserTodosAction action,
        @Nullable Long todoId) {
    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCurrentUserTodos {
        requireNonNull(action, "action");
    }
}
