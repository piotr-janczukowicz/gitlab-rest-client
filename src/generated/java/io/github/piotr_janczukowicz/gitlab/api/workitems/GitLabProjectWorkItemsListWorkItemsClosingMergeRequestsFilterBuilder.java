package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsListWorkItemsClosingMergeRequestsFilterBuilder {

    private String cursor;

    private GitLabProjectWorkItemsListWorkItemsClosingMergeRequestsFilterBuilder() {}

    public static GitLabProjectWorkItemsListWorkItemsClosingMergeRequestsFilterBuilder builder() {
        return new GitLabProjectWorkItemsListWorkItemsClosingMergeRequestsFilterBuilder();
    }

    public static GitLabProjectWorkItemsListWorkItemsClosingMergeRequestsFilterBuilder builder(final GitLabProjectWorkItemsListWorkItemsClosingMergeRequestsFilter from) {
        return new GitLabProjectWorkItemsListWorkItemsClosingMergeRequestsFilterBuilder()
                .cursor(from.cursor());
    }

    public GitLabProjectWorkItemsListWorkItemsClosingMergeRequestsFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsClosingMergeRequestsFilter build() {
        return new GitLabProjectWorkItemsListWorkItemsClosingMergeRequestsFilter(cursor);
    }
}
