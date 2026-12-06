package io.github.piotr_janczukowicz.gitlab.api.projectvulnerabilities;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectVulnerabilitiesCreateNotePayloadBuilder {

    private String body;
    private Boolean confidential;
    private Boolean internal;
    private Instant createdAt;
    private String mergeRequestDiffHeadSha;

    private GitLabProjectVulnerabilitiesCreateNotePayloadBuilder() {}

    public static GitLabProjectVulnerabilitiesCreateNotePayloadBuilder builder() {
        return new GitLabProjectVulnerabilitiesCreateNotePayloadBuilder();
    }

    public static GitLabProjectVulnerabilitiesCreateNotePayloadBuilder builder(final GitLabProjectVulnerabilitiesCreateNotePayload from) {
        return new GitLabProjectVulnerabilitiesCreateNotePayloadBuilder()
                .body(from.body())
                .confidential(from.confidential())
                .internal(from.internal())
                .createdAt(from.createdAt())
                .mergeRequestDiffHeadSha(from.mergeRequestDiffHeadSha());
    }

    public GitLabProjectVulnerabilitiesCreateNotePayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabProjectVulnerabilitiesCreateNotePayloadBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabProjectVulnerabilitiesCreateNotePayloadBuilder internal(final Boolean internal) {
        this.internal = internal;
        return this;
    }

    public GitLabProjectVulnerabilitiesCreateNotePayloadBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabProjectVulnerabilitiesCreateNotePayloadBuilder mergeRequestDiffHeadSha(final String mergeRequestDiffHeadSha) {
        this.mergeRequestDiffHeadSha = mergeRequestDiffHeadSha;
        return this;
    }

    public GitLabProjectVulnerabilitiesCreateNotePayload build() {
        return new GitLabProjectVulnerabilitiesCreateNotePayload(body, confidential, internal, createdAt, mergeRequestDiffHeadSha);
    }
}
