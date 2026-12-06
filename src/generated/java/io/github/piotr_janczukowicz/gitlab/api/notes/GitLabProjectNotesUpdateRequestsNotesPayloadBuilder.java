package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectNotesUpdateRequestsNotesPayloadBuilder {

    private String body;
    private Boolean confidential;

    private GitLabProjectNotesUpdateRequestsNotesPayloadBuilder() {}

    public static GitLabProjectNotesUpdateRequestsNotesPayloadBuilder builder() {
        return new GitLabProjectNotesUpdateRequestsNotesPayloadBuilder();
    }

    public static GitLabProjectNotesUpdateRequestsNotesPayloadBuilder builder(final GitLabProjectNotesUpdateRequestsNotesPayload from) {
        return new GitLabProjectNotesUpdateRequestsNotesPayloadBuilder()
                .body(from.body())
                .confidential(from.confidential());
    }

    public GitLabProjectNotesUpdateRequestsNotesPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabProjectNotesUpdateRequestsNotesPayloadBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabProjectNotesUpdateRequestsNotesPayload build() {
        return new GitLabProjectNotesUpdateRequestsNotesPayload(body, confidential);
    }
}
