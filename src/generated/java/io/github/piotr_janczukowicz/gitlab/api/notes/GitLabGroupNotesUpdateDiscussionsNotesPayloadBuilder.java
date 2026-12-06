package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupNotesUpdateDiscussionsNotesPayloadBuilder {

    private String body;
    private Boolean resolved;

    private GitLabGroupNotesUpdateDiscussionsNotesPayloadBuilder() {}

    public static GitLabGroupNotesUpdateDiscussionsNotesPayloadBuilder builder() {
        return new GitLabGroupNotesUpdateDiscussionsNotesPayloadBuilder();
    }

    public static GitLabGroupNotesUpdateDiscussionsNotesPayloadBuilder builder(final GitLabGroupNotesUpdateDiscussionsNotesPayload from) {
        return new GitLabGroupNotesUpdateDiscussionsNotesPayloadBuilder()
                .body(from.body())
                .resolved(from.resolved());
    }

    public GitLabGroupNotesUpdateDiscussionsNotesPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabGroupNotesUpdateDiscussionsNotesPayloadBuilder resolved(final Boolean resolved) {
        this.resolved = resolved;
        return this;
    }

    public GitLabGroupNotesUpdateDiscussionsNotesPayload build() {
        return new GitLabGroupNotesUpdateDiscussionsNotesPayload(body, resolved);
    }
}
