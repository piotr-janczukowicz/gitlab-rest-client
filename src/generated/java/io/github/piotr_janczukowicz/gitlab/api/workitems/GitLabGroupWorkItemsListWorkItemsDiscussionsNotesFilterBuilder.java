package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsListWorkItemsDiscussionsNotesFilterBuilder {

    private String cursor;

    private GitLabGroupWorkItemsListWorkItemsDiscussionsNotesFilterBuilder() {}

    public static GitLabGroupWorkItemsListWorkItemsDiscussionsNotesFilterBuilder builder() {
        return new GitLabGroupWorkItemsListWorkItemsDiscussionsNotesFilterBuilder();
    }

    public static GitLabGroupWorkItemsListWorkItemsDiscussionsNotesFilterBuilder builder(final GitLabGroupWorkItemsListWorkItemsDiscussionsNotesFilter from) {
        return new GitLabGroupWorkItemsListWorkItemsDiscussionsNotesFilterBuilder()
                .cursor(from.cursor());
    }

    public GitLabGroupWorkItemsListWorkItemsDiscussionsNotesFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsDiscussionsNotesFilter build() {
        return new GitLabGroupWorkItemsListWorkItemsDiscussionsNotesFilter(cursor);
    }
}
