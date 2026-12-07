package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedResourcesFilterBuilder {

    private String cursor;

    private GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedResourcesFilterBuilder() {}

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedResourcesFilterBuilder builder() {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedResourcesFilterBuilder();
    }

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedResourcesFilterBuilder builder(final GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedResourcesFilter from) {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedResourcesFilterBuilder()
                .cursor(from.cursor());
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedResourcesFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedResourcesFilter build() {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedResourcesFilter(cursor);
    }
}
