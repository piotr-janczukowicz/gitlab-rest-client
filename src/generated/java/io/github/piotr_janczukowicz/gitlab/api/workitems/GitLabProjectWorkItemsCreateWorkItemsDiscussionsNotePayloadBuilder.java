package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectWorkItemsCreateWorkItemsDiscussionsNotePayloadBuilder {

    private String body;
    private Instant createdAt;

    private GitLabProjectWorkItemsCreateWorkItemsDiscussionsNotePayloadBuilder() {}

    public static GitLabProjectWorkItemsCreateWorkItemsDiscussionsNotePayloadBuilder builder() {
        return new GitLabProjectWorkItemsCreateWorkItemsDiscussionsNotePayloadBuilder();
    }

    public static GitLabProjectWorkItemsCreateWorkItemsDiscussionsNotePayloadBuilder builder(final GitLabProjectWorkItemsCreateWorkItemsDiscussionsNotePayload from) {
        return new GitLabProjectWorkItemsCreateWorkItemsDiscussionsNotePayloadBuilder()
                .body(from.body())
                .createdAt(from.createdAt());
    }

    public GitLabProjectWorkItemsCreateWorkItemsDiscussionsNotePayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemsDiscussionsNotePayloadBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemsDiscussionsNotePayload build() {
        return new GitLabProjectWorkItemsCreateWorkItemsDiscussionsNotePayload(body, createdAt);
    }
}
