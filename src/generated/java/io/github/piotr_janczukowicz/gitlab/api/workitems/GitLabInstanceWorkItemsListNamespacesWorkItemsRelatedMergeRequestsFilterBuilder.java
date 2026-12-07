package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsListNamespacesWorkItemsRelatedMergeRequestsFilterBuilder {

    private String cursor;

    private GitLabInstanceWorkItemsListNamespacesWorkItemsRelatedMergeRequestsFilterBuilder() {}

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsRelatedMergeRequestsFilterBuilder builder() {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsRelatedMergeRequestsFilterBuilder();
    }

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsRelatedMergeRequestsFilterBuilder builder(final GitLabInstanceWorkItemsListNamespacesWorkItemsRelatedMergeRequestsFilter from) {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsRelatedMergeRequestsFilterBuilder()
                .cursor(from.cursor());
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsRelatedMergeRequestsFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsRelatedMergeRequestsFilter build() {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsRelatedMergeRequestsFilter(cursor);
    }
}
