package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsListWorkItemsClosingMergeRequestsFilterBuilder {

    private String cursor;

    private GitLabGroupWorkItemsListWorkItemsClosingMergeRequestsFilterBuilder() {}

    public static GitLabGroupWorkItemsListWorkItemsClosingMergeRequestsFilterBuilder builder() {
        return new GitLabGroupWorkItemsListWorkItemsClosingMergeRequestsFilterBuilder();
    }

    public static GitLabGroupWorkItemsListWorkItemsClosingMergeRequestsFilterBuilder builder(final GitLabGroupWorkItemsListWorkItemsClosingMergeRequestsFilter from) {
        return new GitLabGroupWorkItemsListWorkItemsClosingMergeRequestsFilterBuilder()
                .cursor(from.cursor());
    }

    public GitLabGroupWorkItemsListWorkItemsClosingMergeRequestsFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsClosingMergeRequestsFilter build() {
        return new GitLabGroupWorkItemsListWorkItemsClosingMergeRequestsFilter(cursor);
    }
}
