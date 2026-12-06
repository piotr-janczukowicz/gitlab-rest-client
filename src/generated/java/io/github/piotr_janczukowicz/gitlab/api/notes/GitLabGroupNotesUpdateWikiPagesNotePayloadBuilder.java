package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupNotesUpdateWikiPagesNotePayloadBuilder {

    private String body;
    private Boolean confidential;

    private GitLabGroupNotesUpdateWikiPagesNotePayloadBuilder() {}

    public static GitLabGroupNotesUpdateWikiPagesNotePayloadBuilder builder() {
        return new GitLabGroupNotesUpdateWikiPagesNotePayloadBuilder();
    }

    public static GitLabGroupNotesUpdateWikiPagesNotePayloadBuilder builder(final GitLabGroupNotesUpdateWikiPagesNotePayload from) {
        return new GitLabGroupNotesUpdateWikiPagesNotePayloadBuilder()
                .body(from.body())
                .confidential(from.confidential());
    }

    public GitLabGroupNotesUpdateWikiPagesNotePayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabGroupNotesUpdateWikiPagesNotePayloadBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabGroupNotesUpdateWikiPagesNotePayload build() {
        return new GitLabGroupNotesUpdateWikiPagesNotePayload(body, confidential);
    }
}
