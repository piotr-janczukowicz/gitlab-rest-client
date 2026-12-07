package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsListNamespacesWorkItemsCurrentUserTodosFilterBuilder {

    private GitLabInstanceWorkItemsListNamespacesWorkItemsCurrentUserTodosState state;
    private String cursor;

    private GitLabInstanceWorkItemsListNamespacesWorkItemsCurrentUserTodosFilterBuilder() {}

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsCurrentUserTodosFilterBuilder builder() {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsCurrentUserTodosFilterBuilder();
    }

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsCurrentUserTodosFilterBuilder builder(final GitLabInstanceWorkItemsListNamespacesWorkItemsCurrentUserTodosFilter from) {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsCurrentUserTodosFilterBuilder()
                .state(from.state())
                .cursor(from.cursor());
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsCurrentUserTodosFilterBuilder state(final GitLabInstanceWorkItemsListNamespacesWorkItemsCurrentUserTodosState state) {
        this.state = state;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsCurrentUserTodosFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsCurrentUserTodosFilter build() {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsCurrentUserTodosFilter(state, cursor);
    }
}
