package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabReleaseEvidenceBuilder {

    private String sha;
    private String filepath;
    private Instant collectedAt;

    private GitLabReleaseEvidenceBuilder() {}

    public static GitLabReleaseEvidenceBuilder builder() {
        return new GitLabReleaseEvidenceBuilder();
    }

    public static GitLabReleaseEvidenceBuilder builder(final GitLabReleaseEvidence from) {
        return new GitLabReleaseEvidenceBuilder()
                .sha(from.sha())
                .filepath(from.filepath())
                .collectedAt(from.collectedAt());
    }

    public GitLabReleaseEvidenceBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitLabReleaseEvidenceBuilder filepath(final String filepath) {
        this.filepath = filepath;
        return this;
    }

    public GitLabReleaseEvidenceBuilder collectedAt(final Instant collectedAt) {
        this.collectedAt = collectedAt;
        return this;
    }

    public GitLabReleaseEvidence build() {
        return new GitLabReleaseEvidence(sha, filepath, collectedAt);
    }
}
