package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsListWorkItemsResourceLabelEventsFilterBuilder {

    private String cursor;

    private GitLabGroupWorkItemsListWorkItemsResourceLabelEventsFilterBuilder() {}

    public static GitLabGroupWorkItemsListWorkItemsResourceLabelEventsFilterBuilder builder() {
        return new GitLabGroupWorkItemsListWorkItemsResourceLabelEventsFilterBuilder();
    }

    public static GitLabGroupWorkItemsListWorkItemsResourceLabelEventsFilterBuilder builder(final GitLabGroupWorkItemsListWorkItemsResourceLabelEventsFilter from) {
        return new GitLabGroupWorkItemsListWorkItemsResourceLabelEventsFilterBuilder()
                .cursor(from.cursor());
    }

    public GitLabGroupWorkItemsListWorkItemsResourceLabelEventsFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsResourceLabelEventsFilter build() {
        return new GitLabGroupWorkItemsListWorkItemsResourceLabelEventsFilter(cursor);
    }
}
