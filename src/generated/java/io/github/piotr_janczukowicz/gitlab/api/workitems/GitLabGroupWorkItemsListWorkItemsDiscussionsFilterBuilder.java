package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsListWorkItemsDiscussionsFilterBuilder {

    private GitLabGroupWorkItemsListWorkItemsDiscussionsSort sort;
    private GitLabGroupWorkItemsListWorkItemsDiscussionsActivityFilter activityFilter;
    private String cursor;

    private GitLabGroupWorkItemsListWorkItemsDiscussionsFilterBuilder() {}

    public static GitLabGroupWorkItemsListWorkItemsDiscussionsFilterBuilder builder() {
        return new GitLabGroupWorkItemsListWorkItemsDiscussionsFilterBuilder();
    }

    public static GitLabGroupWorkItemsListWorkItemsDiscussionsFilterBuilder builder(final GitLabGroupWorkItemsListWorkItemsDiscussionsFilter from) {
        return new GitLabGroupWorkItemsListWorkItemsDiscussionsFilterBuilder()
                .sort(from.sort())
                .activityFilter(from.activityFilter())
                .cursor(from.cursor());
    }

    public GitLabGroupWorkItemsListWorkItemsDiscussionsFilterBuilder sort(final GitLabGroupWorkItemsListWorkItemsDiscussionsSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsDiscussionsFilterBuilder activityFilter(final GitLabGroupWorkItemsListWorkItemsDiscussionsActivityFilter activityFilter) {
        this.activityFilter = activityFilter;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsDiscussionsFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsDiscussionsFilter build() {
        return new GitLabGroupWorkItemsListWorkItemsDiscussionsFilter(sort, activityFilter, cursor);
    }
}
