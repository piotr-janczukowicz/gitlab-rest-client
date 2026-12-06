package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectNotesUpdateRequestsDiscussionsNotesPayloadBuilder {

    private String body;
    private Boolean resolved;

    private GitLabProjectNotesUpdateRequestsDiscussionsNotesPayloadBuilder() {}

    public static GitLabProjectNotesUpdateRequestsDiscussionsNotesPayloadBuilder builder() {
        return new GitLabProjectNotesUpdateRequestsDiscussionsNotesPayloadBuilder();
    }

    public static GitLabProjectNotesUpdateRequestsDiscussionsNotesPayloadBuilder builder(final GitLabProjectNotesUpdateRequestsDiscussionsNotesPayload from) {
        return new GitLabProjectNotesUpdateRequestsDiscussionsNotesPayloadBuilder()
                .body(from.body())
                .resolved(from.resolved());
    }

    public GitLabProjectNotesUpdateRequestsDiscussionsNotesPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabProjectNotesUpdateRequestsDiscussionsNotesPayloadBuilder resolved(final Boolean resolved) {
        this.resolved = resolved;
        return this;
    }

    public GitLabProjectNotesUpdateRequestsDiscussionsNotesPayload build() {
        return new GitLabProjectNotesUpdateRequestsDiscussionsNotesPayload(body, resolved);
    }
}
