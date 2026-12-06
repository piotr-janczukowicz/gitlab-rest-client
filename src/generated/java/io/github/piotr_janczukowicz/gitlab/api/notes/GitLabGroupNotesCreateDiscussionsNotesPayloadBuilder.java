package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabGroupNotesCreateDiscussionsNotesPayloadBuilder {

    private String body;
    private Instant createdAt;

    private GitLabGroupNotesCreateDiscussionsNotesPayloadBuilder() {}

    public static GitLabGroupNotesCreateDiscussionsNotesPayloadBuilder builder() {
        return new GitLabGroupNotesCreateDiscussionsNotesPayloadBuilder();
    }

    public static GitLabGroupNotesCreateDiscussionsNotesPayloadBuilder builder(final GitLabGroupNotesCreateDiscussionsNotesPayload from) {
        return new GitLabGroupNotesCreateDiscussionsNotesPayloadBuilder()
                .body(from.body())
                .createdAt(from.createdAt());
    }

    public GitLabGroupNotesCreateDiscussionsNotesPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabGroupNotesCreateDiscussionsNotesPayloadBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabGroupNotesCreateDiscussionsNotesPayload build() {
        return new GitLabGroupNotesCreateDiscussionsNotesPayload(body, createdAt);
    }
}
