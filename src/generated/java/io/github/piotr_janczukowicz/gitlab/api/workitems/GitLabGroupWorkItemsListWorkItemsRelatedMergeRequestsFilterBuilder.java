package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsListWorkItemsRelatedMergeRequestsFilterBuilder {

    private String cursor;

    private GitLabGroupWorkItemsListWorkItemsRelatedMergeRequestsFilterBuilder() {}

    public static GitLabGroupWorkItemsListWorkItemsRelatedMergeRequestsFilterBuilder builder() {
        return new GitLabGroupWorkItemsListWorkItemsRelatedMergeRequestsFilterBuilder();
    }

    public static GitLabGroupWorkItemsListWorkItemsRelatedMergeRequestsFilterBuilder builder(final GitLabGroupWorkItemsListWorkItemsRelatedMergeRequestsFilter from) {
        return new GitLabGroupWorkItemsListWorkItemsRelatedMergeRequestsFilterBuilder()
                .cursor(from.cursor());
    }

    public GitLabGroupWorkItemsListWorkItemsRelatedMergeRequestsFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsRelatedMergeRequestsFilter build() {
        return new GitLabGroupWorkItemsListWorkItemsRelatedMergeRequestsFilter(cursor);
    }
}
