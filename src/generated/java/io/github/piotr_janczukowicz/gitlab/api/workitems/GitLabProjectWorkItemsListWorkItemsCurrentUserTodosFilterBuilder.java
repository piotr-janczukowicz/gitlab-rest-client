package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsListWorkItemsCurrentUserTodosFilterBuilder {

    private GitLabProjectWorkItemsListWorkItemsCurrentUserTodosState state;
    private String cursor;

    private GitLabProjectWorkItemsListWorkItemsCurrentUserTodosFilterBuilder() {}

    public static GitLabProjectWorkItemsListWorkItemsCurrentUserTodosFilterBuilder builder() {
        return new GitLabProjectWorkItemsListWorkItemsCurrentUserTodosFilterBuilder();
    }

    public static GitLabProjectWorkItemsListWorkItemsCurrentUserTodosFilterBuilder builder(final GitLabProjectWorkItemsListWorkItemsCurrentUserTodosFilter from) {
        return new GitLabProjectWorkItemsListWorkItemsCurrentUserTodosFilterBuilder()
                .state(from.state())
                .cursor(from.cursor());
    }

    public GitLabProjectWorkItemsListWorkItemsCurrentUserTodosFilterBuilder state(final GitLabProjectWorkItemsListWorkItemsCurrentUserTodosState state) {
        this.state = state;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsCurrentUserTodosFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsCurrentUserTodosFilter build() {
        return new GitLabProjectWorkItemsListWorkItemsCurrentUserTodosFilter(state, cursor);
    }
}
