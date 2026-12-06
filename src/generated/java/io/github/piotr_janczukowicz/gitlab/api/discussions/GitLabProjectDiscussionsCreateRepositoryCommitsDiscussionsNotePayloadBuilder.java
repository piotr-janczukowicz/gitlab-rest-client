package io.github.piotr_janczukowicz.gitlab.api.discussions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectDiscussionsCreateRepositoryCommitsDiscussionsNotePayloadBuilder {

    private String body;
    private Instant createdAt;

    private GitLabProjectDiscussionsCreateRepositoryCommitsDiscussionsNotePayloadBuilder() {}

    public static GitLabProjectDiscussionsCreateRepositoryCommitsDiscussionsNotePayloadBuilder builder() {
        return new GitLabProjectDiscussionsCreateRepositoryCommitsDiscussionsNotePayloadBuilder();
    }

    public static GitLabProjectDiscussionsCreateRepositoryCommitsDiscussionsNotePayloadBuilder builder(final GitLabProjectDiscussionsCreateRepositoryCommitsDiscussionsNotePayload from) {
        return new GitLabProjectDiscussionsCreateRepositoryCommitsDiscussionsNotePayloadBuilder()
                .body(from.body())
                .createdAt(from.createdAt());
    }

    public GitLabProjectDiscussionsCreateRepositoryCommitsDiscussionsNotePayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabProjectDiscussionsCreateRepositoryCommitsDiscussionsNotePayloadBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabProjectDiscussionsCreateRepositoryCommitsDiscussionsNotePayload build() {
        return new GitLabProjectDiscussionsCreateRepositoryCommitsDiscussionsNotePayload(body, createdAt);
    }
}
