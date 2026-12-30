package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsListWorkItemsResourceLabelEventsFilterBuilder {

    private String cursor;

    private GitLabProjectWorkItemsListWorkItemsResourceLabelEventsFilterBuilder() {}

    public static GitLabProjectWorkItemsListWorkItemsResourceLabelEventsFilterBuilder builder() {
        return new GitLabProjectWorkItemsListWorkItemsResourceLabelEventsFilterBuilder();
    }

    public static GitLabProjectWorkItemsListWorkItemsResourceLabelEventsFilterBuilder builder(final GitLabProjectWorkItemsListWorkItemsResourceLabelEventsFilter from) {
        return new GitLabProjectWorkItemsListWorkItemsResourceLabelEventsFilterBuilder()
                .cursor(from.cursor());
    }

    public GitLabProjectWorkItemsListWorkItemsResourceLabelEventsFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsResourceLabelEventsFilter build() {
        return new GitLabProjectWorkItemsListWorkItemsResourceLabelEventsFilter(cursor);
    }
}
