package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabGroupNotesCreateEpicsNotesPayloadBuilder {

    private String body;
    private Boolean confidential;
    private Boolean internal;
    private Instant createdAt;
    private String mergeRequestDiffHeadSha;

    private GitLabGroupNotesCreateEpicsNotesPayloadBuilder() {}

    public static GitLabGroupNotesCreateEpicsNotesPayloadBuilder builder() {
        return new GitLabGroupNotesCreateEpicsNotesPayloadBuilder();
    }

    public static GitLabGroupNotesCreateEpicsNotesPayloadBuilder builder(final GitLabGroupNotesCreateEpicsNotesPayload from) {
        return new GitLabGroupNotesCreateEpicsNotesPayloadBuilder()
                .body(from.body())
                .confidential(from.confidential())
                .internal(from.internal())
                .createdAt(from.createdAt())
                .mergeRequestDiffHeadSha(from.mergeRequestDiffHeadSha());
    }

    public GitLabGroupNotesCreateEpicsNotesPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabGroupNotesCreateEpicsNotesPayloadBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabGroupNotesCreateEpicsNotesPayloadBuilder internal(final Boolean internal) {
        this.internal = internal;
        return this;
    }

    public GitLabGroupNotesCreateEpicsNotesPayloadBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabGroupNotesCreateEpicsNotesPayloadBuilder mergeRequestDiffHeadSha(final String mergeRequestDiffHeadSha) {
        this.mergeRequestDiffHeadSha = mergeRequestDiffHeadSha;
        return this;
    }

    public GitLabGroupNotesCreateEpicsNotesPayload build() {
        return new GitLabGroupNotesCreateEpicsNotesPayload(body, confidential, internal, createdAt, mergeRequestDiffHeadSha);
    }
}
