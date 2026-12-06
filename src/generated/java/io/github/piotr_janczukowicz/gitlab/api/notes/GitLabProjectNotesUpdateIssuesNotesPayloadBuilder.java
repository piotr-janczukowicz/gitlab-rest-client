package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectNotesUpdateIssuesNotesPayloadBuilder {

    private String body;
    private Boolean confidential;

    private GitLabProjectNotesUpdateIssuesNotesPayloadBuilder() {}

    public static GitLabProjectNotesUpdateIssuesNotesPayloadBuilder builder() {
        return new GitLabProjectNotesUpdateIssuesNotesPayloadBuilder();
    }

    public static GitLabProjectNotesUpdateIssuesNotesPayloadBuilder builder(final GitLabProjectNotesUpdateIssuesNotesPayload from) {
        return new GitLabProjectNotesUpdateIssuesNotesPayloadBuilder()
                .body(from.body())
                .confidential(from.confidential());
    }

    public GitLabProjectNotesUpdateIssuesNotesPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabProjectNotesUpdateIssuesNotesPayloadBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabProjectNotesUpdateIssuesNotesPayload build() {
        return new GitLabProjectNotesUpdateIssuesNotesPayload(body, confidential);
    }
}
