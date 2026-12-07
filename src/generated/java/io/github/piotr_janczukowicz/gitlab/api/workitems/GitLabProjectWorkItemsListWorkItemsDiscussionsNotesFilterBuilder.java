package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsListWorkItemsDiscussionsNotesFilterBuilder {

    private String cursor;

    private GitLabProjectWorkItemsListWorkItemsDiscussionsNotesFilterBuilder() {}

    public static GitLabProjectWorkItemsListWorkItemsDiscussionsNotesFilterBuilder builder() {
        return new GitLabProjectWorkItemsListWorkItemsDiscussionsNotesFilterBuilder();
    }

    public static GitLabProjectWorkItemsListWorkItemsDiscussionsNotesFilterBuilder builder(final GitLabProjectWorkItemsListWorkItemsDiscussionsNotesFilter from) {
        return new GitLabProjectWorkItemsListWorkItemsDiscussionsNotesFilterBuilder()
                .cursor(from.cursor());
    }

    public GitLabProjectWorkItemsListWorkItemsDiscussionsNotesFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsDiscussionsNotesFilter build() {
        return new GitLabProjectWorkItemsListWorkItemsDiscussionsNotesFilter(cursor);
    }
}
