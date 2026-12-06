package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabGroupNotesCreateWikiPagesNotePayloadBuilder {

    private String body;
    private Boolean confidential;
    private Boolean internal;
    private Instant createdAt;
    private String mergeRequestDiffHeadSha;

    private GitLabGroupNotesCreateWikiPagesNotePayloadBuilder() {}

    public static GitLabGroupNotesCreateWikiPagesNotePayloadBuilder builder() {
        return new GitLabGroupNotesCreateWikiPagesNotePayloadBuilder();
    }

    public static GitLabGroupNotesCreateWikiPagesNotePayloadBuilder builder(final GitLabGroupNotesCreateWikiPagesNotePayload from) {
        return new GitLabGroupNotesCreateWikiPagesNotePayloadBuilder()
                .body(from.body())
                .confidential(from.confidential())
                .internal(from.internal())
                .createdAt(from.createdAt())
                .mergeRequestDiffHeadSha(from.mergeRequestDiffHeadSha());
    }

    public GitLabGroupNotesCreateWikiPagesNotePayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabGroupNotesCreateWikiPagesNotePayloadBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabGroupNotesCreateWikiPagesNotePayloadBuilder internal(final Boolean internal) {
        this.internal = internal;
        return this;
    }

    public GitLabGroupNotesCreateWikiPagesNotePayloadBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabGroupNotesCreateWikiPagesNotePayloadBuilder mergeRequestDiffHeadSha(final String mergeRequestDiffHeadSha) {
        this.mergeRequestDiffHeadSha = mergeRequestDiffHeadSha;
        return this;
    }

    public GitLabGroupNotesCreateWikiPagesNotePayload build() {
        return new GitLabGroupNotesCreateWikiPagesNotePayload(body, confidential, internal, createdAt, mergeRequestDiffHeadSha);
    }
}
