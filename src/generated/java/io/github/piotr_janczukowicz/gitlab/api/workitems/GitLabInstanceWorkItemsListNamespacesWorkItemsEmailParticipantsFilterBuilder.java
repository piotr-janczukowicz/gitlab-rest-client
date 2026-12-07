package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsListNamespacesWorkItemsEmailParticipantsFilterBuilder {

    private String fields;
    private String cursor;

    private GitLabInstanceWorkItemsListNamespacesWorkItemsEmailParticipantsFilterBuilder() {}

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsEmailParticipantsFilterBuilder builder() {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsEmailParticipantsFilterBuilder();
    }

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsEmailParticipantsFilterBuilder builder(final GitLabInstanceWorkItemsListNamespacesWorkItemsEmailParticipantsFilter from) {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsEmailParticipantsFilterBuilder()
                .fields(from.fields())
                .cursor(from.cursor());
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsEmailParticipantsFilterBuilder fields(final String fields) {
        this.fields = fields;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsEmailParticipantsFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsEmailParticipantsFilter build() {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsEmailParticipantsFilter(fields, cursor);
    }
}
