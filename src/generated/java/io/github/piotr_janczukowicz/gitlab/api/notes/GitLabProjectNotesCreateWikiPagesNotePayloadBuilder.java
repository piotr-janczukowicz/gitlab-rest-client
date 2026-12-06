package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectNotesCreateWikiPagesNotePayloadBuilder {

    private String body;
    private Boolean confidential;
    private Boolean internal;
    private Instant createdAt;
    private String mergeRequestDiffHeadSha;

    private GitLabProjectNotesCreateWikiPagesNotePayloadBuilder() {}

    public static GitLabProjectNotesCreateWikiPagesNotePayloadBuilder builder() {
        return new GitLabProjectNotesCreateWikiPagesNotePayloadBuilder();
    }

    public static GitLabProjectNotesCreateWikiPagesNotePayloadBuilder builder(final GitLabProjectNotesCreateWikiPagesNotePayload from) {
        return new GitLabProjectNotesCreateWikiPagesNotePayloadBuilder()
                .body(from.body())
                .confidential(from.confidential())
                .internal(from.internal())
                .createdAt(from.createdAt())
                .mergeRequestDiffHeadSha(from.mergeRequestDiffHeadSha());
    }

    public GitLabProjectNotesCreateWikiPagesNotePayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabProjectNotesCreateWikiPagesNotePayloadBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabProjectNotesCreateWikiPagesNotePayloadBuilder internal(final Boolean internal) {
        this.internal = internal;
        return this;
    }

    public GitLabProjectNotesCreateWikiPagesNotePayloadBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabProjectNotesCreateWikiPagesNotePayloadBuilder mergeRequestDiffHeadSha(final String mergeRequestDiffHeadSha) {
        this.mergeRequestDiffHeadSha = mergeRequestDiffHeadSha;
        return this;
    }

    public GitLabProjectNotesCreateWikiPagesNotePayload build() {
        return new GitLabProjectNotesCreateWikiPagesNotePayload(body, confidential, internal, createdAt, mergeRequestDiffHeadSha);
    }
}
