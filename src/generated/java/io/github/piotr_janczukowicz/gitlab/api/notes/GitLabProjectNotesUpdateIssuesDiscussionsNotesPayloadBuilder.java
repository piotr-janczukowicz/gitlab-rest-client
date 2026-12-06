package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectNotesUpdateIssuesDiscussionsNotesPayloadBuilder {

    private String body;
    private Boolean resolved;

    private GitLabProjectNotesUpdateIssuesDiscussionsNotesPayloadBuilder() {}

    public static GitLabProjectNotesUpdateIssuesDiscussionsNotesPayloadBuilder builder() {
        return new GitLabProjectNotesUpdateIssuesDiscussionsNotesPayloadBuilder();
    }

    public static GitLabProjectNotesUpdateIssuesDiscussionsNotesPayloadBuilder builder(final GitLabProjectNotesUpdateIssuesDiscussionsNotesPayload from) {
        return new GitLabProjectNotesUpdateIssuesDiscussionsNotesPayloadBuilder()
                .body(from.body())
                .resolved(from.resolved());
    }

    public GitLabProjectNotesUpdateIssuesDiscussionsNotesPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabProjectNotesUpdateIssuesDiscussionsNotesPayloadBuilder resolved(final Boolean resolved) {
        this.resolved = resolved;
        return this;
    }

    public GitLabProjectNotesUpdateIssuesDiscussionsNotesPayload build() {
        return new GitLabProjectNotesUpdateIssuesDiscussionsNotesPayload(body, resolved);
    }
}
