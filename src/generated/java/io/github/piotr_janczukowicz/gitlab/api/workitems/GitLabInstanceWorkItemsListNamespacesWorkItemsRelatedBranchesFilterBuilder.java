package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsListNamespacesWorkItemsRelatedBranchesFilterBuilder {

    private String cursor;

    private GitLabInstanceWorkItemsListNamespacesWorkItemsRelatedBranchesFilterBuilder() {}

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsRelatedBranchesFilterBuilder builder() {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsRelatedBranchesFilterBuilder();
    }

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsRelatedBranchesFilterBuilder builder(final GitLabInstanceWorkItemsListNamespacesWorkItemsRelatedBranchesFilter from) {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsRelatedBranchesFilterBuilder()
                .cursor(from.cursor());
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsRelatedBranchesFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsRelatedBranchesFilter build() {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsRelatedBranchesFilter(cursor);
    }
}
