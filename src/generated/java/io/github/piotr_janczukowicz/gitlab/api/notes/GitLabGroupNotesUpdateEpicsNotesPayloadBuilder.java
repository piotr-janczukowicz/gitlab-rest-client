package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupNotesUpdateEpicsNotesPayloadBuilder {

    private String body;
    private Boolean confidential;

    private GitLabGroupNotesUpdateEpicsNotesPayloadBuilder() {}

    public static GitLabGroupNotesUpdateEpicsNotesPayloadBuilder builder() {
        return new GitLabGroupNotesUpdateEpicsNotesPayloadBuilder();
    }

    public static GitLabGroupNotesUpdateEpicsNotesPayloadBuilder builder(final GitLabGroupNotesUpdateEpicsNotesPayload from) {
        return new GitLabGroupNotesUpdateEpicsNotesPayloadBuilder()
                .body(from.body())
                .confidential(from.confidential());
    }

    public GitLabGroupNotesUpdateEpicsNotesPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabGroupNotesUpdateEpicsNotesPayloadBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabGroupNotesUpdateEpicsNotesPayload build() {
        return new GitLabGroupNotesUpdateEpicsNotesPayload(body, confidential);
    }
}
