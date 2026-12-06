package io.github.piotr_janczukowicz.gitlab.api.discussions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectDiscussionsCreateIssuesDiscussionsPayloadBuilder {

    private String body;
    private Instant createdAt;

    private GitLabProjectDiscussionsCreateIssuesDiscussionsPayloadBuilder() {}

    public static GitLabProjectDiscussionsCreateIssuesDiscussionsPayloadBuilder builder() {
        return new GitLabProjectDiscussionsCreateIssuesDiscussionsPayloadBuilder();
    }

    public static GitLabProjectDiscussionsCreateIssuesDiscussionsPayloadBuilder builder(final GitLabProjectDiscussionsCreateIssuesDiscussionsPayload from) {
        return new GitLabProjectDiscussionsCreateIssuesDiscussionsPayloadBuilder()
                .body(from.body())
                .createdAt(from.createdAt());
    }

    public GitLabProjectDiscussionsCreateIssuesDiscussionsPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabProjectDiscussionsCreateIssuesDiscussionsPayloadBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabProjectDiscussionsCreateIssuesDiscussionsPayload build() {
        return new GitLabProjectDiscussionsCreateIssuesDiscussionsPayload(body, createdAt);
    }
}
