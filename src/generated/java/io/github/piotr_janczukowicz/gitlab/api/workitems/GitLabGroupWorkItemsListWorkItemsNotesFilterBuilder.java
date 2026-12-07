package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsListWorkItemsNotesFilterBuilder {

    private GitLabGroupWorkItemsListWorkItemsNotesOrderBy orderBy;
    private GitLabGroupWorkItemsListWorkItemsNotesSort sort;
    private GitLabGroupWorkItemsListWorkItemsNotesActivityFilter activityFilter;
    private String cursor;

    private GitLabGroupWorkItemsListWorkItemsNotesFilterBuilder() {}

    public static GitLabGroupWorkItemsListWorkItemsNotesFilterBuilder builder() {
        return new GitLabGroupWorkItemsListWorkItemsNotesFilterBuilder();
    }

    public static GitLabGroupWorkItemsListWorkItemsNotesFilterBuilder builder(final GitLabGroupWorkItemsListWorkItemsNotesFilter from) {
        return new GitLabGroupWorkItemsListWorkItemsNotesFilterBuilder()
                .orderBy(from.orderBy())
                .sort(from.sort())
                .activityFilter(from.activityFilter())
                .cursor(from.cursor());
    }

    public GitLabGroupWorkItemsListWorkItemsNotesFilterBuilder orderBy(final GitLabGroupWorkItemsListWorkItemsNotesOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsNotesFilterBuilder sort(final GitLabGroupWorkItemsListWorkItemsNotesSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsNotesFilterBuilder activityFilter(final GitLabGroupWorkItemsListWorkItemsNotesActivityFilter activityFilter) {
        this.activityFilter = activityFilter;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsNotesFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsNotesFilter build() {
        return new GitLabGroupWorkItemsListWorkItemsNotesFilter(orderBy, sort, activityFilter, cursor);
    }
}
