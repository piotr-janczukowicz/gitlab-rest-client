package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectWorkItemsCreateWorkItemsDiscussionPayloadBuilder {

    private String body;
    private Boolean internal;
    private Instant createdAt;

    private GitLabProjectWorkItemsCreateWorkItemsDiscussionPayloadBuilder() {}

    public static GitLabProjectWorkItemsCreateWorkItemsDiscussionPayloadBuilder builder() {
        return new GitLabProjectWorkItemsCreateWorkItemsDiscussionPayloadBuilder();
    }

    public static GitLabProjectWorkItemsCreateWorkItemsDiscussionPayloadBuilder builder(final GitLabProjectWorkItemsCreateWorkItemsDiscussionPayload from) {
        return new GitLabProjectWorkItemsCreateWorkItemsDiscussionPayloadBuilder()
                .body(from.body())
                .internal(from.internal())
                .createdAt(from.createdAt());
    }

    public GitLabProjectWorkItemsCreateWorkItemsDiscussionPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemsDiscussionPayloadBuilder internal(final Boolean internal) {
        this.internal = internal;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemsDiscussionPayloadBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemsDiscussionPayload build() {
        return new GitLabProjectWorkItemsCreateWorkItemsDiscussionPayload(body, internal, createdAt);
    }
}
