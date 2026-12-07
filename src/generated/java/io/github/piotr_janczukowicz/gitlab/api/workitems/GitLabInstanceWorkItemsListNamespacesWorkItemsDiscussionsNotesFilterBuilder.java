package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsNotesFilterBuilder {

    private String cursor;

    private GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsNotesFilterBuilder() {}

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsNotesFilterBuilder builder() {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsNotesFilterBuilder();
    }

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsNotesFilterBuilder builder(final GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsNotesFilter from) {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsNotesFilterBuilder()
                .cursor(from.cursor());
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsNotesFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsNotesFilter build() {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsNotesFilter(cursor);
    }
}
