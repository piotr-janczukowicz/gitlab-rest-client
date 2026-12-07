package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsUpdateWorkItemsNotePayloadBuilder {

    private String body;

    private GitLabGroupWorkItemsUpdateWorkItemsNotePayloadBuilder() {}

    public static GitLabGroupWorkItemsUpdateWorkItemsNotePayloadBuilder builder() {
        return new GitLabGroupWorkItemsUpdateWorkItemsNotePayloadBuilder();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemsNotePayloadBuilder builder(final GitLabGroupWorkItemsUpdateWorkItemsNotePayload from) {
        return new GitLabGroupWorkItemsUpdateWorkItemsNotePayloadBuilder()
                .body(from.body());
    }

    public GitLabGroupWorkItemsUpdateWorkItemsNotePayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemsNotePayload build() {
        return new GitLabGroupWorkItemsUpdateWorkItemsNotePayload(body);
    }
}
