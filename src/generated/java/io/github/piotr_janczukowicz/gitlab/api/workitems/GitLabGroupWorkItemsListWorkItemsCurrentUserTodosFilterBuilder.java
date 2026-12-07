package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsListWorkItemsCurrentUserTodosFilterBuilder {

    private GitLabGroupWorkItemsListWorkItemsCurrentUserTodosState state;
    private String cursor;

    private GitLabGroupWorkItemsListWorkItemsCurrentUserTodosFilterBuilder() {}

    public static GitLabGroupWorkItemsListWorkItemsCurrentUserTodosFilterBuilder builder() {
        return new GitLabGroupWorkItemsListWorkItemsCurrentUserTodosFilterBuilder();
    }

    public static GitLabGroupWorkItemsListWorkItemsCurrentUserTodosFilterBuilder builder(final GitLabGroupWorkItemsListWorkItemsCurrentUserTodosFilter from) {
        return new GitLabGroupWorkItemsListWorkItemsCurrentUserTodosFilterBuilder()
                .state(from.state())
                .cursor(from.cursor());
    }

    public GitLabGroupWorkItemsListWorkItemsCurrentUserTodosFilterBuilder state(final GitLabGroupWorkItemsListWorkItemsCurrentUserTodosState state) {
        this.state = state;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsCurrentUserTodosFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsCurrentUserTodosFilter build() {
        return new GitLabGroupWorkItemsListWorkItemsCurrentUserTodosFilter(state, cursor);
    }
}
