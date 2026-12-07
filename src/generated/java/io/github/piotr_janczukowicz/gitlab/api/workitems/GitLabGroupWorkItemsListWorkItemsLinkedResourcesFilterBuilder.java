package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsListWorkItemsLinkedResourcesFilterBuilder {

    private String cursor;

    private GitLabGroupWorkItemsListWorkItemsLinkedResourcesFilterBuilder() {}

    public static GitLabGroupWorkItemsListWorkItemsLinkedResourcesFilterBuilder builder() {
        return new GitLabGroupWorkItemsListWorkItemsLinkedResourcesFilterBuilder();
    }

    public static GitLabGroupWorkItemsListWorkItemsLinkedResourcesFilterBuilder builder(final GitLabGroupWorkItemsListWorkItemsLinkedResourcesFilter from) {
        return new GitLabGroupWorkItemsListWorkItemsLinkedResourcesFilterBuilder()
                .cursor(from.cursor());
    }

    public GitLabGroupWorkItemsListWorkItemsLinkedResourcesFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsLinkedResourcesFilter build() {
        return new GitLabGroupWorkItemsListWorkItemsLinkedResourcesFilter(cursor);
    }
}
