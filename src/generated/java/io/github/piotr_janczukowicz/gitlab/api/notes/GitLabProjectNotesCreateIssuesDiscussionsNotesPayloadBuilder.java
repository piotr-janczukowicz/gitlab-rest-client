package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectNotesCreateIssuesDiscussionsNotesPayloadBuilder {

    private String body;
    private Instant createdAt;

    private GitLabProjectNotesCreateIssuesDiscussionsNotesPayloadBuilder() {}

    public static GitLabProjectNotesCreateIssuesDiscussionsNotesPayloadBuilder builder() {
        return new GitLabProjectNotesCreateIssuesDiscussionsNotesPayloadBuilder();
    }

    public static GitLabProjectNotesCreateIssuesDiscussionsNotesPayloadBuilder builder(final GitLabProjectNotesCreateIssuesDiscussionsNotesPayload from) {
        return new GitLabProjectNotesCreateIssuesDiscussionsNotesPayloadBuilder()
                .body(from.body())
                .createdAt(from.createdAt());
    }

    public GitLabProjectNotesCreateIssuesDiscussionsNotesPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabProjectNotesCreateIssuesDiscussionsNotesPayloadBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabProjectNotesCreateIssuesDiscussionsNotesPayload build() {
        return new GitLabProjectNotesCreateIssuesDiscussionsNotesPayload(body, createdAt);
    }
}
