package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsListWorkItemsRelatedBranchesFilterBuilder {

    private String cursor;

    private GitLabProjectWorkItemsListWorkItemsRelatedBranchesFilterBuilder() {}

    public static GitLabProjectWorkItemsListWorkItemsRelatedBranchesFilterBuilder builder() {
        return new GitLabProjectWorkItemsListWorkItemsRelatedBranchesFilterBuilder();
    }

    public static GitLabProjectWorkItemsListWorkItemsRelatedBranchesFilterBuilder builder(final GitLabProjectWorkItemsListWorkItemsRelatedBranchesFilter from) {
        return new GitLabProjectWorkItemsListWorkItemsRelatedBranchesFilterBuilder()
                .cursor(from.cursor());
    }

    public GitLabProjectWorkItemsListWorkItemsRelatedBranchesFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsRelatedBranchesFilter build() {
        return new GitLabProjectWorkItemsListWorkItemsRelatedBranchesFilter(cursor);
    }
}
