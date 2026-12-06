package io.github.piotr_janczukowicz.gitlab.api.discussions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabGroupDiscussionsCreatePayloadBuilder {

    private String body;
    private Instant createdAt;

    private GitLabGroupDiscussionsCreatePayloadBuilder() {}

    public static GitLabGroupDiscussionsCreatePayloadBuilder builder() {
        return new GitLabGroupDiscussionsCreatePayloadBuilder();
    }

    public static GitLabGroupDiscussionsCreatePayloadBuilder builder(final GitLabGroupDiscussionsCreatePayload from) {
        return new GitLabGroupDiscussionsCreatePayloadBuilder()
                .body(from.body())
                .createdAt(from.createdAt());
    }

    public GitLabGroupDiscussionsCreatePayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabGroupDiscussionsCreatePayloadBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabGroupDiscussionsCreatePayload build() {
        return new GitLabGroupDiscussionsCreatePayload(body, createdAt);
    }
}
