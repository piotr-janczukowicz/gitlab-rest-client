package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsUpdateWorkItemsNotePayloadBuilder {

    private String body;

    private GitLabProjectWorkItemsUpdateWorkItemsNotePayloadBuilder() {}

    public static GitLabProjectWorkItemsUpdateWorkItemsNotePayloadBuilder builder() {
        return new GitLabProjectWorkItemsUpdateWorkItemsNotePayloadBuilder();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemsNotePayloadBuilder builder(final GitLabProjectWorkItemsUpdateWorkItemsNotePayload from) {
        return new GitLabProjectWorkItemsUpdateWorkItemsNotePayloadBuilder()
                .body(from.body());
    }

    public GitLabProjectWorkItemsUpdateWorkItemsNotePayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemsNotePayload build() {
        return new GitLabProjectWorkItemsUpdateWorkItemsNotePayload(body);
    }
}
