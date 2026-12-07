package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsListNamespacesWorkItemsClosingMergeRequestsFilterBuilder {

    private String cursor;

    private GitLabInstanceWorkItemsListNamespacesWorkItemsClosingMergeRequestsFilterBuilder() {}

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsClosingMergeRequestsFilterBuilder builder() {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsClosingMergeRequestsFilterBuilder();
    }

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsClosingMergeRequestsFilterBuilder builder(final GitLabInstanceWorkItemsListNamespacesWorkItemsClosingMergeRequestsFilter from) {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsClosingMergeRequestsFilterBuilder()
                .cursor(from.cursor());
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsClosingMergeRequestsFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsClosingMergeRequestsFilter build() {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsClosingMergeRequestsFilter(cursor);
    }
}
