package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCurrentUserTodosBuilder {

    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCurrentUserTodosAction action;
    private Long todoId;

    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCurrentUserTodosBuilder() {}

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCurrentUserTodosBuilder builder() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCurrentUserTodosBuilder();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCurrentUserTodosBuilder builder(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCurrentUserTodos from) {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCurrentUserTodosBuilder()
                .action(from.action())
                .todoId(from.todoId());
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCurrentUserTodosBuilder action(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCurrentUserTodosAction action) {
        this.action = action;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCurrentUserTodosBuilder todoId(final Long todoId) {
        this.todoId = todoId;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCurrentUserTodos build() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCurrentUserTodos(action, todoId);
    }
}
