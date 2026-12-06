package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectNotesCreateIssuesNotesPayloadBuilder {

    private String body;
    private Boolean confidential;
    private Boolean internal;
    private Instant createdAt;
    private String mergeRequestDiffHeadSha;

    private GitLabProjectNotesCreateIssuesNotesPayloadBuilder() {}

    public static GitLabProjectNotesCreateIssuesNotesPayloadBuilder builder() {
        return new GitLabProjectNotesCreateIssuesNotesPayloadBuilder();
    }

    public static GitLabProjectNotesCreateIssuesNotesPayloadBuilder builder(final GitLabProjectNotesCreateIssuesNotesPayload from) {
        return new GitLabProjectNotesCreateIssuesNotesPayloadBuilder()
                .body(from.body())
                .confidential(from.confidential())
                .internal(from.internal())
                .createdAt(from.createdAt())
                .mergeRequestDiffHeadSha(from.mergeRequestDiffHeadSha());
    }

    public GitLabProjectNotesCreateIssuesNotesPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabProjectNotesCreateIssuesNotesPayloadBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabProjectNotesCreateIssuesNotesPayloadBuilder internal(final Boolean internal) {
        this.internal = internal;
        return this;
    }

    public GitLabProjectNotesCreateIssuesNotesPayloadBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabProjectNotesCreateIssuesNotesPayloadBuilder mergeRequestDiffHeadSha(final String mergeRequestDiffHeadSha) {
        this.mergeRequestDiffHeadSha = mergeRequestDiffHeadSha;
        return this;
    }

    public GitLabProjectNotesCreateIssuesNotesPayload build() {
        return new GitLabProjectNotesCreateIssuesNotesPayload(body, confidential, internal, createdAt, mergeRequestDiffHeadSha);
    }
}
