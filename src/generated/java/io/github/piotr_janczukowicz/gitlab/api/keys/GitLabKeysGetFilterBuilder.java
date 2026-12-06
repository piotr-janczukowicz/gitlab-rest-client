package io.github.piotr_janczukowicz.gitlab.api.keys;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabKeysGetFilterBuilder {

    private String fingerprint;

    private GitLabKeysGetFilterBuilder() {}

    public static GitLabKeysGetFilterBuilder builder() {
        return new GitLabKeysGetFilterBuilder();
    }

    public static GitLabKeysGetFilterBuilder builder(final GitLabKeysGetFilter from) {
        return new GitLabKeysGetFilterBuilder()
                .fingerprint(from.fingerprint());
    }

    public GitLabKeysGetFilterBuilder fingerprint(final String fingerprint) {
        this.fingerprint = fingerprint;
        return this;
    }

    public GitLabKeysGetFilter build() {
        return new GitLabKeysGetFilter(fingerprint);
    }
}
