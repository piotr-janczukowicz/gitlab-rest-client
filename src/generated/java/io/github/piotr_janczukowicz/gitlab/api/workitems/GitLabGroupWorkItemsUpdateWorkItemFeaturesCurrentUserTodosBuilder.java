package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsUpdateWorkItemFeaturesCurrentUserTodosBuilder {

    private GitLabGroupWorkItemsUpdateWorkItemFeaturesCurrentUserTodosAction action;
    private Long todoId;

    private GitLabGroupWorkItemsUpdateWorkItemFeaturesCurrentUserTodosBuilder() {}

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesCurrentUserTodosBuilder builder() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesCurrentUserTodosBuilder();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesCurrentUserTodosBuilder builder(final GitLabGroupWorkItemsUpdateWorkItemFeaturesCurrentUserTodos from) {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesCurrentUserTodosBuilder()
                .action(from.action())
                .todoId(from.todoId());
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesCurrentUserTodosBuilder action(final GitLabGroupWorkItemsUpdateWorkItemFeaturesCurrentUserTodosAction action) {
        this.action = action;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesCurrentUserTodosBuilder todoId(final Long todoId) {
        this.todoId = todoId;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesCurrentUserTodos build() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesCurrentUserTodos(action, todoId);
    }
}
