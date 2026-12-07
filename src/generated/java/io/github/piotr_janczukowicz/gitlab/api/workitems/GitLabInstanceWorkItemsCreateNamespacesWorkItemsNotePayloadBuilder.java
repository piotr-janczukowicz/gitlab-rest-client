package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabInstanceWorkItemsCreateNamespacesWorkItemsNotePayloadBuilder {

    private String body;
    private Boolean internal;
    private Instant createdAt;

    private GitLabInstanceWorkItemsCreateNamespacesWorkItemsNotePayloadBuilder() {}

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemsNotePayloadBuilder builder() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemsNotePayloadBuilder();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemsNotePayloadBuilder builder(final GitLabInstanceWorkItemsCreateNamespacesWorkItemsNotePayload from) {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemsNotePayloadBuilder()
                .body(from.body())
                .internal(from.internal())
                .createdAt(from.createdAt());
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemsNotePayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemsNotePayloadBuilder internal(final Boolean internal) {
        this.internal = internal;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemsNotePayloadBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemsNotePayload build() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemsNotePayload(body, internal, createdAt);
    }
}
