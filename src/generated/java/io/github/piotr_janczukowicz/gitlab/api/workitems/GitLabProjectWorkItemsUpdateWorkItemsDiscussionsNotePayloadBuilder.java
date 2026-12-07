package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsUpdateWorkItemsDiscussionsNotePayloadBuilder {

    private String body;
    private Boolean resolved;

    private GitLabProjectWorkItemsUpdateWorkItemsDiscussionsNotePayloadBuilder() {}

    public static GitLabProjectWorkItemsUpdateWorkItemsDiscussionsNotePayloadBuilder builder() {
        return new GitLabProjectWorkItemsUpdateWorkItemsDiscussionsNotePayloadBuilder();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemsDiscussionsNotePayloadBuilder builder(final GitLabProjectWorkItemsUpdateWorkItemsDiscussionsNotePayload from) {
        return new GitLabProjectWorkItemsUpdateWorkItemsDiscussionsNotePayloadBuilder()
                .body(from.body())
                .resolved(from.resolved());
    }

    public GitLabProjectWorkItemsUpdateWorkItemsDiscussionsNotePayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemsDiscussionsNotePayloadBuilder resolved(final Boolean resolved) {
        this.resolved = resolved;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemsDiscussionsNotePayload build() {
        return new GitLabProjectWorkItemsUpdateWorkItemsDiscussionsNotePayload(body, resolved);
    }
}
