package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabIssuableReferencesBuilder {

    private String shortValue;
    private String relative;
    private String full;

    private GitLabIssuableReferencesBuilder() {}

    public static GitLabIssuableReferencesBuilder builder() {
        return new GitLabIssuableReferencesBuilder();
    }

    public static GitLabIssuableReferencesBuilder builder(final GitLabIssuableReferences from) {
        return new GitLabIssuableReferencesBuilder()
                .shortValue(from.shortValue())
                .relative(from.relative())
                .full(from.full());
    }

    public GitLabIssuableReferencesBuilder shortValue(final String shortValue) {
        this.shortValue = shortValue;
        return this;
    }

    public GitLabIssuableReferencesBuilder relative(final String relative) {
        this.relative = relative;
        return this;
    }

    public GitLabIssuableReferencesBuilder full(final String full) {
        this.full = full;
        return this;
    }

    public GitLabIssuableReferences build() {
        return new GitLabIssuableReferences(shortValue, relative, full);
    }
}
