package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsListWorkItemsLinkedResourcesFilterBuilder {

    private String cursor;

    private GitLabProjectWorkItemsListWorkItemsLinkedResourcesFilterBuilder() {}

    public static GitLabProjectWorkItemsListWorkItemsLinkedResourcesFilterBuilder builder() {
        return new GitLabProjectWorkItemsListWorkItemsLinkedResourcesFilterBuilder();
    }

    public static GitLabProjectWorkItemsListWorkItemsLinkedResourcesFilterBuilder builder(final GitLabProjectWorkItemsListWorkItemsLinkedResourcesFilter from) {
        return new GitLabProjectWorkItemsListWorkItemsLinkedResourcesFilterBuilder()
                .cursor(from.cursor());
    }

    public GitLabProjectWorkItemsListWorkItemsLinkedResourcesFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsLinkedResourcesFilter build() {
        return new GitLabProjectWorkItemsListWorkItemsLinkedResourcesFilter(cursor);
    }
}
