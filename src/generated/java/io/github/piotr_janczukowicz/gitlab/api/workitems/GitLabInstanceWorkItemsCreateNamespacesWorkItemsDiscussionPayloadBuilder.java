package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabInstanceWorkItemsCreateNamespacesWorkItemsDiscussionPayloadBuilder {

    private String body;
    private Boolean internal;
    private Instant createdAt;

    private GitLabInstanceWorkItemsCreateNamespacesWorkItemsDiscussionPayloadBuilder() {}

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemsDiscussionPayloadBuilder builder() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemsDiscussionPayloadBuilder();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemsDiscussionPayloadBuilder builder(final GitLabInstanceWorkItemsCreateNamespacesWorkItemsDiscussionPayload from) {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemsDiscussionPayloadBuilder()
                .body(from.body())
                .internal(from.internal())
                .createdAt(from.createdAt());
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemsDiscussionPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemsDiscussionPayloadBuilder internal(final Boolean internal) {
        this.internal = internal;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemsDiscussionPayloadBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemsDiscussionPayload build() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemsDiscussionPayload(body, internal, createdAt);
    }
}
