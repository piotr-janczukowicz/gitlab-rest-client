package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsUpdateWorkItemFeaturesCurrentUserTodosBuilder {

    private GitLabProjectWorkItemsUpdateWorkItemFeaturesCurrentUserTodosAction action;
    private Long todoId;

    private GitLabProjectWorkItemsUpdateWorkItemFeaturesCurrentUserTodosBuilder() {}

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesCurrentUserTodosBuilder builder() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesCurrentUserTodosBuilder();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesCurrentUserTodosBuilder builder(final GitLabProjectWorkItemsUpdateWorkItemFeaturesCurrentUserTodos from) {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesCurrentUserTodosBuilder()
                .action(from.action())
                .todoId(from.todoId());
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesCurrentUserTodosBuilder action(final GitLabProjectWorkItemsUpdateWorkItemFeaturesCurrentUserTodosAction action) {
        this.action = action;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesCurrentUserTodosBuilder todoId(final Long todoId) {
        this.todoId = todoId;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesCurrentUserTodos build() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesCurrentUserTodos(action, todoId);
    }
}
