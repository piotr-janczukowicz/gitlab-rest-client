package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectNotesUpdateSnippetsDiscussionsNotesPayloadBuilder {

    private String body;
    private Boolean resolved;

    private GitLabProjectNotesUpdateSnippetsDiscussionsNotesPayloadBuilder() {}

    public static GitLabProjectNotesUpdateSnippetsDiscussionsNotesPayloadBuilder builder() {
        return new GitLabProjectNotesUpdateSnippetsDiscussionsNotesPayloadBuilder();
    }

    public static GitLabProjectNotesUpdateSnippetsDiscussionsNotesPayloadBuilder builder(final GitLabProjectNotesUpdateSnippetsDiscussionsNotesPayload from) {
        return new GitLabProjectNotesUpdateSnippetsDiscussionsNotesPayloadBuilder()
                .body(from.body())
                .resolved(from.resolved());
    }

    public GitLabProjectNotesUpdateSnippetsDiscussionsNotesPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabProjectNotesUpdateSnippetsDiscussionsNotesPayloadBuilder resolved(final Boolean resolved) {
        this.resolved = resolved;
        return this;
    }

    public GitLabProjectNotesUpdateSnippetsDiscussionsNotesPayload build() {
        return new GitLabProjectNotesUpdateSnippetsDiscussionsNotesPayload(body, resolved);
    }
}
