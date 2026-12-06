package io.github.piotr_janczukowicz.gitlab.api.discussions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectDiscussionsUpdateRepositoryCommitsDiscussionsNotePayloadBuilder {

    private String body;
    private Boolean resolved;

    private GitLabProjectDiscussionsUpdateRepositoryCommitsDiscussionsNotePayloadBuilder() {}

    public static GitLabProjectDiscussionsUpdateRepositoryCommitsDiscussionsNotePayloadBuilder builder() {
        return new GitLabProjectDiscussionsUpdateRepositoryCommitsDiscussionsNotePayloadBuilder();
    }

    public static GitLabProjectDiscussionsUpdateRepositoryCommitsDiscussionsNotePayloadBuilder builder(final GitLabProjectDiscussionsUpdateRepositoryCommitsDiscussionsNotePayload from) {
        return new GitLabProjectDiscussionsUpdateRepositoryCommitsDiscussionsNotePayloadBuilder()
                .body(from.body())
                .resolved(from.resolved());
    }

    public GitLabProjectDiscussionsUpdateRepositoryCommitsDiscussionsNotePayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabProjectDiscussionsUpdateRepositoryCommitsDiscussionsNotePayloadBuilder resolved(final Boolean resolved) {
        this.resolved = resolved;
        return this;
    }

    public GitLabProjectDiscussionsUpdateRepositoryCommitsDiscussionsNotePayload build() {
        return new GitLabProjectDiscussionsUpdateRepositoryCommitsDiscussionsNotePayload(body, resolved);
    }
}
