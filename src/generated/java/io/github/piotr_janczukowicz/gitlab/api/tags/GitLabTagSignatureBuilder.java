package io.github.piotr_janczukowicz.gitlab.api.tags;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabTagSignatureBuilder {

    private GitLabTagSignatureType signatureType;
    private Map<String, Object> signature;

    private GitLabTagSignatureBuilder() {}

    public static GitLabTagSignatureBuilder builder() {
        return new GitLabTagSignatureBuilder();
    }

    public static GitLabTagSignatureBuilder builder(final GitLabTagSignature from) {
        return new GitLabTagSignatureBuilder()
                .signatureType(from.signatureType())
                .signature(from.signature());
    }

    public GitLabTagSignatureBuilder signatureType(final GitLabTagSignatureType signatureType) {
        this.signatureType = signatureType;
        return this;
    }

    public GitLabTagSignatureBuilder signature(final Map<String, Object> signature) {
        this.signature = signature;
        return this;
    }

    public GitLabTagSignature build() {
        return new GitLabTagSignature(signatureType, signature);
    }
}
