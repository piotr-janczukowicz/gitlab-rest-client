package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsFilterBuilder {

    private GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsSort sort;
    private GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsActivityFilter activityFilter;
    private String cursor;

    private GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsFilterBuilder() {}

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsFilterBuilder builder() {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsFilterBuilder();
    }

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsFilterBuilder builder(final GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsFilter from) {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsFilterBuilder()
                .sort(from.sort())
                .activityFilter(from.activityFilter())
                .cursor(from.cursor());
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsFilterBuilder sort(final GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsFilterBuilder activityFilter(final GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsActivityFilter activityFilter) {
        this.activityFilter = activityFilter;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsFilter build() {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsFilter(sort, activityFilter, cursor);
    }
}
