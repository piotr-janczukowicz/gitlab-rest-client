package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsListWorkItemsRelatedBranchesFilterBuilder {

    private String cursor;

    private GitLabGroupWorkItemsListWorkItemsRelatedBranchesFilterBuilder() {}

    public static GitLabGroupWorkItemsListWorkItemsRelatedBranchesFilterBuilder builder() {
        return new GitLabGroupWorkItemsListWorkItemsRelatedBranchesFilterBuilder();
    }

    public static GitLabGroupWorkItemsListWorkItemsRelatedBranchesFilterBuilder builder(final GitLabGroupWorkItemsListWorkItemsRelatedBranchesFilter from) {
        return new GitLabGroupWorkItemsListWorkItemsRelatedBranchesFilterBuilder()
                .cursor(from.cursor());
    }

    public GitLabGroupWorkItemsListWorkItemsRelatedBranchesFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsRelatedBranchesFilter build() {
        return new GitLabGroupWorkItemsListWorkItemsRelatedBranchesFilter(cursor);
    }
}
