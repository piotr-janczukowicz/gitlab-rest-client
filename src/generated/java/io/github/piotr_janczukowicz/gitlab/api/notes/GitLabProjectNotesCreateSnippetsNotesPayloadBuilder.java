package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectNotesCreateSnippetsNotesPayloadBuilder {

    private String body;
    private Boolean confidential;
    private Boolean internal;
    private Instant createdAt;
    private String mergeRequestDiffHeadSha;

    private GitLabProjectNotesCreateSnippetsNotesPayloadBuilder() {}

    public static GitLabProjectNotesCreateSnippetsNotesPayloadBuilder builder() {
        return new GitLabProjectNotesCreateSnippetsNotesPayloadBuilder();
    }

    public static GitLabProjectNotesCreateSnippetsNotesPayloadBuilder builder(final GitLabProjectNotesCreateSnippetsNotesPayload from) {
        return new GitLabProjectNotesCreateSnippetsNotesPayloadBuilder()
                .body(from.body())
                .confidential(from.confidential())
                .internal(from.internal())
                .createdAt(from.createdAt())
                .mergeRequestDiffHeadSha(from.mergeRequestDiffHeadSha());
    }

    public GitLabProjectNotesCreateSnippetsNotesPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabProjectNotesCreateSnippetsNotesPayloadBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabProjectNotesCreateSnippetsNotesPayloadBuilder internal(final Boolean internal) {
        this.internal = internal;
        return this;
    }

    public GitLabProjectNotesCreateSnippetsNotesPayloadBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabProjectNotesCreateSnippetsNotesPayloadBuilder mergeRequestDiffHeadSha(final String mergeRequestDiffHeadSha) {
        this.mergeRequestDiffHeadSha = mergeRequestDiffHeadSha;
        return this;
    }

    public GitLabProjectNotesCreateSnippetsNotesPayload build() {
        return new GitLabProjectNotesCreateSnippetsNotesPayload(body, confidential, internal, createdAt, mergeRequestDiffHeadSha);
    }
}
