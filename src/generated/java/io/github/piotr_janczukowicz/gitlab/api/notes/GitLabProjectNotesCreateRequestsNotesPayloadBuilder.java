package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectNotesCreateRequestsNotesPayloadBuilder {

    private String body;
    private Boolean confidential;
    private Boolean internal;
    private Instant createdAt;
    private String mergeRequestDiffHeadSha;

    private GitLabProjectNotesCreateRequestsNotesPayloadBuilder() {}

    public static GitLabProjectNotesCreateRequestsNotesPayloadBuilder builder() {
        return new GitLabProjectNotesCreateRequestsNotesPayloadBuilder();
    }

    public static GitLabProjectNotesCreateRequestsNotesPayloadBuilder builder(final GitLabProjectNotesCreateRequestsNotesPayload from) {
        return new GitLabProjectNotesCreateRequestsNotesPayloadBuilder()
                .body(from.body())
                .confidential(from.confidential())
                .internal(from.internal())
                .createdAt(from.createdAt())
                .mergeRequestDiffHeadSha(from.mergeRequestDiffHeadSha());
    }

    public GitLabProjectNotesCreateRequestsNotesPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabProjectNotesCreateRequestsNotesPayloadBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabProjectNotesCreateRequestsNotesPayloadBuilder internal(final Boolean internal) {
        this.internal = internal;
        return this;
    }

    public GitLabProjectNotesCreateRequestsNotesPayloadBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabProjectNotesCreateRequestsNotesPayloadBuilder mergeRequestDiffHeadSha(final String mergeRequestDiffHeadSha) {
        this.mergeRequestDiffHeadSha = mergeRequestDiffHeadSha;
        return this;
    }

    public GitLabProjectNotesCreateRequestsNotesPayload build() {
        return new GitLabProjectNotesCreateRequestsNotesPayload(body, confidential, internal, createdAt, mergeRequestDiffHeadSha);
    }
}
