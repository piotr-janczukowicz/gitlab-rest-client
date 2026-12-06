package io.github.piotr_janczukowicz.gitlab.api.draftnotes;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectDraftNotesUpdatePayloadBuilder {

    private String note;
    private GitLabProjectDraftNotesUpdatePosition position;

    private GitLabProjectDraftNotesUpdatePayloadBuilder() {}

    public static GitLabProjectDraftNotesUpdatePayloadBuilder builder() {
        return new GitLabProjectDraftNotesUpdatePayloadBuilder();
    }

    public static GitLabProjectDraftNotesUpdatePayloadBuilder builder(final GitLabProjectDraftNotesUpdatePayload from) {
        return new GitLabProjectDraftNotesUpdatePayloadBuilder()
                .note(from.note())
                .position(from.position());
    }

    public GitLabProjectDraftNotesUpdatePayloadBuilder note(final String note) {
        this.note = note;
        return this;
    }

    public GitLabProjectDraftNotesUpdatePayloadBuilder position(final GitLabProjectDraftNotesUpdatePosition position) {
        this.position = position;
        return this;
    }

    public GitLabProjectDraftNotesUpdatePayload build() {
        return new GitLabProjectDraftNotesUpdatePayload(note, position);
    }
}
