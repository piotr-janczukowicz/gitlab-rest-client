package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabCiResetTokenResultBuilder {

    private String token;
    private Instant tokenExpiresAt;

    private GitLabCiResetTokenResultBuilder() {}

    public static GitLabCiResetTokenResultBuilder builder() {
        return new GitLabCiResetTokenResultBuilder();
    }

    public static GitLabCiResetTokenResultBuilder builder(final GitLabCiResetTokenResult from) {
        return new GitLabCiResetTokenResultBuilder()
                .token(from.token())
                .tokenExpiresAt(from.tokenExpiresAt());
    }

    public GitLabCiResetTokenResultBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabCiResetTokenResultBuilder tokenExpiresAt(final Instant tokenExpiresAt) {
        this.tokenExpiresAt = tokenExpiresAt;
        return this;
    }

    public GitLabCiResetTokenResult build() {
        return new GitLabCiResetTokenResult(token, tokenExpiresAt);
    }
}
