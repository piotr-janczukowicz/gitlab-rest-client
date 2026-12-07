package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsListWorkItemsRelatedMergeRequestsFilterBuilder {

    private String cursor;

    private GitLabProjectWorkItemsListWorkItemsRelatedMergeRequestsFilterBuilder() {}

    public static GitLabProjectWorkItemsListWorkItemsRelatedMergeRequestsFilterBuilder builder() {
        return new GitLabProjectWorkItemsListWorkItemsRelatedMergeRequestsFilterBuilder();
    }

    public static GitLabProjectWorkItemsListWorkItemsRelatedMergeRequestsFilterBuilder builder(final GitLabProjectWorkItemsListWorkItemsRelatedMergeRequestsFilter from) {
        return new GitLabProjectWorkItemsListWorkItemsRelatedMergeRequestsFilterBuilder()
                .cursor(from.cursor());
    }

    public GitLabProjectWorkItemsListWorkItemsRelatedMergeRequestsFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsRelatedMergeRequestsFilter build() {
        return new GitLabProjectWorkItemsListWorkItemsRelatedMergeRequestsFilter(cursor);
    }
}
