package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectNotesUpdateWikiPagesNotePayloadBuilder {

    private String body;
    private Boolean confidential;

    private GitLabProjectNotesUpdateWikiPagesNotePayloadBuilder() {}

    public static GitLabProjectNotesUpdateWikiPagesNotePayloadBuilder builder() {
        return new GitLabProjectNotesUpdateWikiPagesNotePayloadBuilder();
    }

    public static GitLabProjectNotesUpdateWikiPagesNotePayloadBuilder builder(final GitLabProjectNotesUpdateWikiPagesNotePayload from) {
        return new GitLabProjectNotesUpdateWikiPagesNotePayloadBuilder()
                .body(from.body())
                .confidential(from.confidential());
    }

    public GitLabProjectNotesUpdateWikiPagesNotePayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabProjectNotesUpdateWikiPagesNotePayloadBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabProjectNotesUpdateWikiPagesNotePayload build() {
        return new GitLabProjectNotesUpdateWikiPagesNotePayload(body, confidential);
    }
}
