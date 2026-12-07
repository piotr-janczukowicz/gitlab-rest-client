package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsListWorkItemsNotesFilterBuilder {

    private GitLabProjectWorkItemsListWorkItemsNotesOrderBy orderBy;
    private GitLabProjectWorkItemsListWorkItemsNotesSort sort;
    private GitLabProjectWorkItemsListWorkItemsNotesActivityFilter activityFilter;
    private String cursor;

    private GitLabProjectWorkItemsListWorkItemsNotesFilterBuilder() {}

    public static GitLabProjectWorkItemsListWorkItemsNotesFilterBuilder builder() {
        return new GitLabProjectWorkItemsListWorkItemsNotesFilterBuilder();
    }

    public static GitLabProjectWorkItemsListWorkItemsNotesFilterBuilder builder(final GitLabProjectWorkItemsListWorkItemsNotesFilter from) {
        return new GitLabProjectWorkItemsListWorkItemsNotesFilterBuilder()
                .orderBy(from.orderBy())
                .sort(from.sort())
                .activityFilter(from.activityFilter())
                .cursor(from.cursor());
    }

    public GitLabProjectWorkItemsListWorkItemsNotesFilterBuilder orderBy(final GitLabProjectWorkItemsListWorkItemsNotesOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsNotesFilterBuilder sort(final GitLabProjectWorkItemsListWorkItemsNotesSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsNotesFilterBuilder activityFilter(final GitLabProjectWorkItemsListWorkItemsNotesActivityFilter activityFilter) {
        this.activityFilter = activityFilter;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsNotesFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsNotesFilter build() {
        return new GitLabProjectWorkItemsListWorkItemsNotesFilter(orderBy, sort, activityFilter, cursor);
    }
}
