package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectNotesUpdateSnippetsNotesPayloadBuilder {

    private String body;
    private Boolean confidential;

    private GitLabProjectNotesUpdateSnippetsNotesPayloadBuilder() {}

    public static GitLabProjectNotesUpdateSnippetsNotesPayloadBuilder builder() {
        return new GitLabProjectNotesUpdateSnippetsNotesPayloadBuilder();
    }

    public static GitLabProjectNotesUpdateSnippetsNotesPayloadBuilder builder(final GitLabProjectNotesUpdateSnippetsNotesPayload from) {
        return new GitLabProjectNotesUpdateSnippetsNotesPayloadBuilder()
                .body(from.body())
                .confidential(from.confidential());
    }

    public GitLabProjectNotesUpdateSnippetsNotesPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabProjectNotesUpdateSnippetsNotesPayloadBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabProjectNotesUpdateSnippetsNotesPayload build() {
        return new GitLabProjectNotesUpdateSnippetsNotesPayload(body, confidential);
    }
}
