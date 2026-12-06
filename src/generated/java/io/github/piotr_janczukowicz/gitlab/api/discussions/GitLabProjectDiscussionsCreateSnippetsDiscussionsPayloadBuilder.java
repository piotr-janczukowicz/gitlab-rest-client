package io.github.piotr_janczukowicz.gitlab.api.discussions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectDiscussionsCreateSnippetsDiscussionsPayloadBuilder {

    private String body;
    private Instant createdAt;

    private GitLabProjectDiscussionsCreateSnippetsDiscussionsPayloadBuilder() {}

    public static GitLabProjectDiscussionsCreateSnippetsDiscussionsPayloadBuilder builder() {
        return new GitLabProjectDiscussionsCreateSnippetsDiscussionsPayloadBuilder();
    }

    public static GitLabProjectDiscussionsCreateSnippetsDiscussionsPayloadBuilder builder(final GitLabProjectDiscussionsCreateSnippetsDiscussionsPayload from) {
        return new GitLabProjectDiscussionsCreateSnippetsDiscussionsPayloadBuilder()
                .body(from.body())
                .createdAt(from.createdAt());
    }

    public GitLabProjectDiscussionsCreateSnippetsDiscussionsPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabProjectDiscussionsCreateSnippetsDiscussionsPayloadBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabProjectDiscussionsCreateSnippetsDiscussionsPayload build() {
        return new GitLabProjectDiscussionsCreateSnippetsDiscussionsPayload(body, createdAt);
    }
}
