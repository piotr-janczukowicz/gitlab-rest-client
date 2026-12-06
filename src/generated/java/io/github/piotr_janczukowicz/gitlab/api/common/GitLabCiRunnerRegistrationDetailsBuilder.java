package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabCiRunnerRegistrationDetailsBuilder {

    private Long id;
    private String token;
    private Instant tokenExpiresAt;

    private GitLabCiRunnerRegistrationDetailsBuilder() {}

    public static GitLabCiRunnerRegistrationDetailsBuilder builder() {
        return new GitLabCiRunnerRegistrationDetailsBuilder();
    }

    public static GitLabCiRunnerRegistrationDetailsBuilder builder(final GitLabCiRunnerRegistrationDetails from) {
        return new GitLabCiRunnerRegistrationDetailsBuilder()
                .id(from.id())
                .token(from.token())
                .tokenExpiresAt(from.tokenExpiresAt());
    }

    public GitLabCiRunnerRegistrationDetailsBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabCiRunnerRegistrationDetailsBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabCiRunnerRegistrationDetailsBuilder tokenExpiresAt(final Instant tokenExpiresAt) {
        this.tokenExpiresAt = tokenExpiresAt;
        return this;
    }

    public GitLabCiRunnerRegistrationDetails build() {
        return new GitLabCiRunnerRegistrationDetails(id, token, tokenExpiresAt);
    }
}
