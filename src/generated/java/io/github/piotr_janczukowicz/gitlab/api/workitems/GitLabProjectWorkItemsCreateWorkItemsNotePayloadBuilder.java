package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectWorkItemsCreateWorkItemsNotePayloadBuilder {

    private String body;
    private Boolean internal;
    private Instant createdAt;

    private GitLabProjectWorkItemsCreateWorkItemsNotePayloadBuilder() {}

    public static GitLabProjectWorkItemsCreateWorkItemsNotePayloadBuilder builder() {
        return new GitLabProjectWorkItemsCreateWorkItemsNotePayloadBuilder();
    }

    public static GitLabProjectWorkItemsCreateWorkItemsNotePayloadBuilder builder(final GitLabProjectWorkItemsCreateWorkItemsNotePayload from) {
        return new GitLabProjectWorkItemsCreateWorkItemsNotePayloadBuilder()
                .body(from.body())
                .internal(from.internal())
                .createdAt(from.createdAt());
    }

    public GitLabProjectWorkItemsCreateWorkItemsNotePayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemsNotePayloadBuilder internal(final Boolean internal) {
        this.internal = internal;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemsNotePayloadBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemsNotePayload build() {
        return new GitLabProjectWorkItemsCreateWorkItemsNotePayload(body, internal, createdAt);
    }
}
