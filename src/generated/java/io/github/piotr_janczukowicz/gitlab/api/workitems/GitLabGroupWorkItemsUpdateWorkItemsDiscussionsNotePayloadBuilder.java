package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsUpdateWorkItemsDiscussionsNotePayloadBuilder {

    private String body;
    private Boolean resolved;

    private GitLabGroupWorkItemsUpdateWorkItemsDiscussionsNotePayloadBuilder() {}

    public static GitLabGroupWorkItemsUpdateWorkItemsDiscussionsNotePayloadBuilder builder() {
        return new GitLabGroupWorkItemsUpdateWorkItemsDiscussionsNotePayloadBuilder();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemsDiscussionsNotePayloadBuilder builder(final GitLabGroupWorkItemsUpdateWorkItemsDiscussionsNotePayload from) {
        return new GitLabGroupWorkItemsUpdateWorkItemsDiscussionsNotePayloadBuilder()
                .body(from.body())
                .resolved(from.resolved());
    }

    public GitLabGroupWorkItemsUpdateWorkItemsDiscussionsNotePayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemsDiscussionsNotePayloadBuilder resolved(final Boolean resolved) {
        this.resolved = resolved;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemsDiscussionsNotePayload build() {
        return new GitLabGroupWorkItemsUpdateWorkItemsDiscussionsNotePayload(body, resolved);
    }
}
