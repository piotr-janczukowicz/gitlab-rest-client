package io.github.piotr_janczukowicz.gitlab.api.discussions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectCommitDiscussionCreatePayloadBuilder {

    private String body;
    private Instant createdAt;
    private GitLabProjectCommitDiscussionCreatePosition position;

    private GitLabProjectCommitDiscussionCreatePayloadBuilder() {}

    public static GitLabProjectCommitDiscussionCreatePayloadBuilder builder() {
        return new GitLabProjectCommitDiscussionCreatePayloadBuilder();
    }

    public static GitLabProjectCommitDiscussionCreatePayloadBuilder builder(final GitLabProjectCommitDiscussionCreatePayload from) {
        return new GitLabProjectCommitDiscussionCreatePayloadBuilder()
                .body(from.body())
                .createdAt(from.createdAt())
                .position(from.position());
    }

    public GitLabProjectCommitDiscussionCreatePayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabProjectCommitDiscussionCreatePayloadBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabProjectCommitDiscussionCreatePayloadBuilder position(final GitLabProjectCommitDiscussionCreatePosition position) {
        this.position = position;
        return this;
    }

    public GitLabProjectCommitDiscussionCreatePayload build() {
        return new GitLabProjectCommitDiscussionCreatePayload(body, createdAt, position);
    }
}
