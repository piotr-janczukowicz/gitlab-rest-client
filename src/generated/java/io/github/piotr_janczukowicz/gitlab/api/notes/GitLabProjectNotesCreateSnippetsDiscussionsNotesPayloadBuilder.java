package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectNotesCreateSnippetsDiscussionsNotesPayloadBuilder {

    private String body;
    private Instant createdAt;

    private GitLabProjectNotesCreateSnippetsDiscussionsNotesPayloadBuilder() {}

    public static GitLabProjectNotesCreateSnippetsDiscussionsNotesPayloadBuilder builder() {
        return new GitLabProjectNotesCreateSnippetsDiscussionsNotesPayloadBuilder();
    }

    public static GitLabProjectNotesCreateSnippetsDiscussionsNotesPayloadBuilder builder(final GitLabProjectNotesCreateSnippetsDiscussionsNotesPayload from) {
        return new GitLabProjectNotesCreateSnippetsDiscussionsNotesPayloadBuilder()
                .body(from.body())
                .createdAt(from.createdAt());
    }

    public GitLabProjectNotesCreateSnippetsDiscussionsNotesPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabProjectNotesCreateSnippetsDiscussionsNotesPayloadBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabProjectNotesCreateSnippetsDiscussionsNotesPayload build() {
        return new GitLabProjectNotesCreateSnippetsDiscussionsNotesPayload(body, createdAt);
    }
}
