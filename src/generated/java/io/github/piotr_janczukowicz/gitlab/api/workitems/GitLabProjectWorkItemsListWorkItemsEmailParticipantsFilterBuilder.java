package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsListWorkItemsEmailParticipantsFilterBuilder {

    private String fields;
    private String cursor;

    private GitLabProjectWorkItemsListWorkItemsEmailParticipantsFilterBuilder() {}

    public static GitLabProjectWorkItemsListWorkItemsEmailParticipantsFilterBuilder builder() {
        return new GitLabProjectWorkItemsListWorkItemsEmailParticipantsFilterBuilder();
    }

    public static GitLabProjectWorkItemsListWorkItemsEmailParticipantsFilterBuilder builder(final GitLabProjectWorkItemsListWorkItemsEmailParticipantsFilter from) {
        return new GitLabProjectWorkItemsListWorkItemsEmailParticipantsFilterBuilder()
                .fields(from.fields())
                .cursor(from.cursor());
    }

    public GitLabProjectWorkItemsListWorkItemsEmailParticipantsFilterBuilder fields(final String fields) {
        this.fields = fields;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsEmailParticipantsFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsEmailParticipantsFilter build() {
        return new GitLabProjectWorkItemsListWorkItemsEmailParticipantsFilter(fields, cursor);
    }
}
