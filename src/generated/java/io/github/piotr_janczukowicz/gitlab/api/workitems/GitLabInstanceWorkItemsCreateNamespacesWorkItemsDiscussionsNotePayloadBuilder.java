package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabInstanceWorkItemsCreateNamespacesWorkItemsDiscussionsNotePayloadBuilder {

    private String body;
    private Instant createdAt;

    private GitLabInstanceWorkItemsCreateNamespacesWorkItemsDiscussionsNotePayloadBuilder() {}

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemsDiscussionsNotePayloadBuilder builder() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemsDiscussionsNotePayloadBuilder();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemsDiscussionsNotePayloadBuilder builder(final GitLabInstanceWorkItemsCreateNamespacesWorkItemsDiscussionsNotePayload from) {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemsDiscussionsNotePayloadBuilder()
                .body(from.body())
                .createdAt(from.createdAt());
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemsDiscussionsNotePayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemsDiscussionsNotePayloadBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemsDiscussionsNotePayload build() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemsDiscussionsNotePayload(body, createdAt);
    }
}
