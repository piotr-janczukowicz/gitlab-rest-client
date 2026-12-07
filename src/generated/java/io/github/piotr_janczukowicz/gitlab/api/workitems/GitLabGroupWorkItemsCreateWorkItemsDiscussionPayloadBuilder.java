package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabGroupWorkItemsCreateWorkItemsDiscussionPayloadBuilder {

    private String body;
    private Boolean internal;
    private Instant createdAt;

    private GitLabGroupWorkItemsCreateWorkItemsDiscussionPayloadBuilder() {}

    public static GitLabGroupWorkItemsCreateWorkItemsDiscussionPayloadBuilder builder() {
        return new GitLabGroupWorkItemsCreateWorkItemsDiscussionPayloadBuilder();
    }

    public static GitLabGroupWorkItemsCreateWorkItemsDiscussionPayloadBuilder builder(final GitLabGroupWorkItemsCreateWorkItemsDiscussionPayload from) {
        return new GitLabGroupWorkItemsCreateWorkItemsDiscussionPayloadBuilder()
                .body(from.body())
                .internal(from.internal())
                .createdAt(from.createdAt());
    }

    public GitLabGroupWorkItemsCreateWorkItemsDiscussionPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemsDiscussionPayloadBuilder internal(final Boolean internal) {
        this.internal = internal;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemsDiscussionPayloadBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemsDiscussionPayload build() {
        return new GitLabGroupWorkItemsCreateWorkItemsDiscussionPayload(body, internal, createdAt);
    }
}
