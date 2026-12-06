package io.github.piotr_janczukowicz.gitlab.api.discussions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectDiscussionsCreateRequestsDiscussionsPayloadBuilder {

    private String body;
    private Instant createdAt;
    private GitLabProjectDiscussionsCreateRequestsDiscussionsPosition position;

    private GitLabProjectDiscussionsCreateRequestsDiscussionsPayloadBuilder() {}

    public static GitLabProjectDiscussionsCreateRequestsDiscussionsPayloadBuilder builder() {
        return new GitLabProjectDiscussionsCreateRequestsDiscussionsPayloadBuilder();
    }

    public static GitLabProjectDiscussionsCreateRequestsDiscussionsPayloadBuilder builder(final GitLabProjectDiscussionsCreateRequestsDiscussionsPayload from) {
        return new GitLabProjectDiscussionsCreateRequestsDiscussionsPayloadBuilder()
                .body(from.body())
                .createdAt(from.createdAt())
                .position(from.position());
    }

    public GitLabProjectDiscussionsCreateRequestsDiscussionsPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabProjectDiscussionsCreateRequestsDiscussionsPayloadBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabProjectDiscussionsCreateRequestsDiscussionsPayloadBuilder position(final GitLabProjectDiscussionsCreateRequestsDiscussionsPosition position) {
        this.position = position;
        return this;
    }

    public GitLabProjectDiscussionsCreateRequestsDiscussionsPayload build() {
        return new GitLabProjectDiscussionsCreateRequestsDiscussionsPayload(body, createdAt, position);
    }
}
