package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsListNamespacesWorkItemsResourceLabelEventsFilterBuilder {

    private String cursor;

    private GitLabInstanceWorkItemsListNamespacesWorkItemsResourceLabelEventsFilterBuilder() {}

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsResourceLabelEventsFilterBuilder builder() {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsResourceLabelEventsFilterBuilder();
    }

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsResourceLabelEventsFilterBuilder builder(final GitLabInstanceWorkItemsListNamespacesWorkItemsResourceLabelEventsFilter from) {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsResourceLabelEventsFilterBuilder()
                .cursor(from.cursor());
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsResourceLabelEventsFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsResourceLabelEventsFilter build() {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsResourceLabelEventsFilter(cursor);
    }
}
