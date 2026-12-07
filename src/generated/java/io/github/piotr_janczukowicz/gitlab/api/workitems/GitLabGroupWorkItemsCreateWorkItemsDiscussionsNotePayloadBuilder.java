package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabGroupWorkItemsCreateWorkItemsDiscussionsNotePayloadBuilder {

    private String body;
    private Instant createdAt;

    private GitLabGroupWorkItemsCreateWorkItemsDiscussionsNotePayloadBuilder() {}

    public static GitLabGroupWorkItemsCreateWorkItemsDiscussionsNotePayloadBuilder builder() {
        return new GitLabGroupWorkItemsCreateWorkItemsDiscussionsNotePayloadBuilder();
    }

    public static GitLabGroupWorkItemsCreateWorkItemsDiscussionsNotePayloadBuilder builder(final GitLabGroupWorkItemsCreateWorkItemsDiscussionsNotePayload from) {
        return new GitLabGroupWorkItemsCreateWorkItemsDiscussionsNotePayloadBuilder()
                .body(from.body())
                .createdAt(from.createdAt());
    }

    public GitLabGroupWorkItemsCreateWorkItemsDiscussionsNotePayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemsDiscussionsNotePayloadBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemsDiscussionsNotePayload build() {
        return new GitLabGroupWorkItemsCreateWorkItemsDiscussionsNotePayload(body, createdAt);
    }
}
