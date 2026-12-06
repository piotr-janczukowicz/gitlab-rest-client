package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabProjectServiceAccountsRotatePersonalAccessTokenPayloadBuilder {

    private LocalDate expiresAt;

    private GitLabProjectServiceAccountsRotatePersonalAccessTokenPayloadBuilder() {}

    public static GitLabProjectServiceAccountsRotatePersonalAccessTokenPayloadBuilder builder() {
        return new GitLabProjectServiceAccountsRotatePersonalAccessTokenPayloadBuilder();
    }

    public static GitLabProjectServiceAccountsRotatePersonalAccessTokenPayloadBuilder builder(final GitLabProjectServiceAccountsRotatePersonalAccessTokenPayload from) {
        return new GitLabProjectServiceAccountsRotatePersonalAccessTokenPayloadBuilder()
                .expiresAt(from.expiresAt());
    }

    public GitLabProjectServiceAccountsRotatePersonalAccessTokenPayloadBuilder expiresAt(final LocalDate expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabProjectServiceAccountsRotatePersonalAccessTokenPayload build() {
        return new GitLabProjectServiceAccountsRotatePersonalAccessTokenPayload(expiresAt);
    }
}
