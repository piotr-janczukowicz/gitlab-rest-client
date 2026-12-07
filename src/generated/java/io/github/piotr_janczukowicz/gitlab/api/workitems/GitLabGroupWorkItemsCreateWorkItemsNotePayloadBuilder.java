package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabGroupWorkItemsCreateWorkItemsNotePayloadBuilder {

    private String body;
    private Boolean internal;
    private Instant createdAt;

    private GitLabGroupWorkItemsCreateWorkItemsNotePayloadBuilder() {}

    public static GitLabGroupWorkItemsCreateWorkItemsNotePayloadBuilder builder() {
        return new GitLabGroupWorkItemsCreateWorkItemsNotePayloadBuilder();
    }

    public static GitLabGroupWorkItemsCreateWorkItemsNotePayloadBuilder builder(final GitLabGroupWorkItemsCreateWorkItemsNotePayload from) {
        return new GitLabGroupWorkItemsCreateWorkItemsNotePayloadBuilder()
                .body(from.body())
                .internal(from.internal())
                .createdAt(from.createdAt());
    }

    public GitLabGroupWorkItemsCreateWorkItemsNotePayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemsNotePayloadBuilder internal(final Boolean internal) {
        this.internal = internal;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemsNotePayloadBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemsNotePayload build() {
        return new GitLabGroupWorkItemsCreateWorkItemsNotePayload(body, internal, createdAt);
    }
}
