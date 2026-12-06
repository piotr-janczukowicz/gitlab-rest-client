package io.github.piotr_janczukowicz.gitlab.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabCommitSignatureBuilder {

    private String signatureType;
    private Map<String, Object> signature;
    private String commitSource;

    private GitLabCommitSignatureBuilder() {}

    public static GitLabCommitSignatureBuilder builder() {
        return new GitLabCommitSignatureBuilder();
    }

    public static GitLabCommitSignatureBuilder builder(final GitLabCommitSignature from) {
        return new GitLabCommitSignatureBuilder()
                .signatureType(from.signatureType())
                .signature(from.signature())
                .commitSource(from.commitSource());
    }

    public GitLabCommitSignatureBuilder signatureType(final String signatureType) {
        this.signatureType = signatureType;
        return this;
    }

    public GitLabCommitSignatureBuilder signature(final Map<String, Object> signature) {
        this.signature = signature;
        return this;
    }

    public GitLabCommitSignatureBuilder commitSource(final String commitSource) {
        this.commitSource = commitSource;
        return this;
    }

    public GitLabCommitSignature build() {
        return new GitLabCommitSignature(signatureType, signature, commitSource);
    }
}
