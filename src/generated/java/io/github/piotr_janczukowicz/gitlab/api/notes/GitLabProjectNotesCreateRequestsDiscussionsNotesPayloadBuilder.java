package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectNotesCreateRequestsDiscussionsNotesPayloadBuilder {

    private String body;
    private Instant createdAt;

    private GitLabProjectNotesCreateRequestsDiscussionsNotesPayloadBuilder() {}

    public static GitLabProjectNotesCreateRequestsDiscussionsNotesPayloadBuilder builder() {
        return new GitLabProjectNotesCreateRequestsDiscussionsNotesPayloadBuilder();
    }

    public static GitLabProjectNotesCreateRequestsDiscussionsNotesPayloadBuilder builder(final GitLabProjectNotesCreateRequestsDiscussionsNotesPayload from) {
        return new GitLabProjectNotesCreateRequestsDiscussionsNotesPayloadBuilder()
                .body(from.body())
                .createdAt(from.createdAt());
    }

    public GitLabProjectNotesCreateRequestsDiscussionsNotesPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabProjectNotesCreateRequestsDiscussionsNotesPayloadBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabProjectNotesCreateRequestsDiscussionsNotesPayload build() {
        return new GitLabProjectNotesCreateRequestsDiscussionsNotesPayload(body, createdAt);
    }
}
