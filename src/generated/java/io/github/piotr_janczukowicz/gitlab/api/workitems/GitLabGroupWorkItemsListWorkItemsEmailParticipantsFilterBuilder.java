package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsListWorkItemsEmailParticipantsFilterBuilder {

    private String fields;
    private String cursor;

    private GitLabGroupWorkItemsListWorkItemsEmailParticipantsFilterBuilder() {}

    public static GitLabGroupWorkItemsListWorkItemsEmailParticipantsFilterBuilder builder() {
        return new GitLabGroupWorkItemsListWorkItemsEmailParticipantsFilterBuilder();
    }

    public static GitLabGroupWorkItemsListWorkItemsEmailParticipantsFilterBuilder builder(final GitLabGroupWorkItemsListWorkItemsEmailParticipantsFilter from) {
        return new GitLabGroupWorkItemsListWorkItemsEmailParticipantsFilterBuilder()
                .fields(from.fields())
                .cursor(from.cursor());
    }

    public GitLabGroupWorkItemsListWorkItemsEmailParticipantsFilterBuilder fields(final String fields) {
        this.fields = fields;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsEmailParticipantsFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsEmailParticipantsFilter build() {
        return new GitLabGroupWorkItemsListWorkItemsEmailParticipantsFilter(fields, cursor);
    }
}
