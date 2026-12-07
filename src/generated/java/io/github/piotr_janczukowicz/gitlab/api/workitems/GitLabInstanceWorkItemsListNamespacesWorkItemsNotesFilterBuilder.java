package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsListNamespacesWorkItemsNotesFilterBuilder {

    private GitLabInstanceWorkItemsListNamespacesWorkItemsNotesOrderBy orderBy;
    private GitLabInstanceWorkItemsListNamespacesWorkItemsNotesSort sort;
    private GitLabInstanceWorkItemsListNamespacesWorkItemsNotesActivityFilter activityFilter;
    private String cursor;

    private GitLabInstanceWorkItemsListNamespacesWorkItemsNotesFilterBuilder() {}

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsNotesFilterBuilder builder() {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsNotesFilterBuilder();
    }

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsNotesFilterBuilder builder(final GitLabInstanceWorkItemsListNamespacesWorkItemsNotesFilter from) {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsNotesFilterBuilder()
                .orderBy(from.orderBy())
                .sort(from.sort())
                .activityFilter(from.activityFilter())
                .cursor(from.cursor());
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsNotesFilterBuilder orderBy(final GitLabInstanceWorkItemsListNamespacesWorkItemsNotesOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsNotesFilterBuilder sort(final GitLabInstanceWorkItemsListNamespacesWorkItemsNotesSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsNotesFilterBuilder activityFilter(final GitLabInstanceWorkItemsListNamespacesWorkItemsNotesActivityFilter activityFilter) {
        this.activityFilter = activityFilter;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsNotesFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsNotesFilter build() {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsNotesFilter(orderBy, sort, activityFilter, cursor);
    }
}
