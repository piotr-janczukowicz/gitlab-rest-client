package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsListWorkItemsDiscussionsFilterBuilder {

    private GitLabProjectWorkItemsListWorkItemsDiscussionsSort sort;
    private GitLabProjectWorkItemsListWorkItemsDiscussionsActivityFilter activityFilter;
    private String cursor;

    private GitLabProjectWorkItemsListWorkItemsDiscussionsFilterBuilder() {}

    public static GitLabProjectWorkItemsListWorkItemsDiscussionsFilterBuilder builder() {
        return new GitLabProjectWorkItemsListWorkItemsDiscussionsFilterBuilder();
    }

    public static GitLabProjectWorkItemsListWorkItemsDiscussionsFilterBuilder builder(final GitLabProjectWorkItemsListWorkItemsDiscussionsFilter from) {
        return new GitLabProjectWorkItemsListWorkItemsDiscussionsFilterBuilder()
                .sort(from.sort())
                .activityFilter(from.activityFilter())
                .cursor(from.cursor());
    }

    public GitLabProjectWorkItemsListWorkItemsDiscussionsFilterBuilder sort(final GitLabProjectWorkItemsListWorkItemsDiscussionsSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsDiscussionsFilterBuilder activityFilter(final GitLabProjectWorkItemsListWorkItemsDiscussionsActivityFilter activityFilter) {
        this.activityFilter = activityFilter;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsDiscussionsFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsDiscussionsFilter build() {
        return new GitLabProjectWorkItemsListWorkItemsDiscussionsFilter(sort, activityFilter, cursor);
    }
}
