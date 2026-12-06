package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabGroupServiceAccountsRotatePersonalAccessTokenPayloadBuilder {

    private LocalDate expiresAt;

    private GitLabGroupServiceAccountsRotatePersonalAccessTokenPayloadBuilder() {}

    public static GitLabGroupServiceAccountsRotatePersonalAccessTokenPayloadBuilder builder() {
        return new GitLabGroupServiceAccountsRotatePersonalAccessTokenPayloadBuilder();
    }

    public static GitLabGroupServiceAccountsRotatePersonalAccessTokenPayloadBuilder builder(final GitLabGroupServiceAccountsRotatePersonalAccessTokenPayload from) {
        return new GitLabGroupServiceAccountsRotatePersonalAccessTokenPayloadBuilder()
                .expiresAt(from.expiresAt());
    }

    public GitLabGroupServiceAccountsRotatePersonalAccessTokenPayloadBuilder expiresAt(final LocalDate expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabGroupServiceAccountsRotatePersonalAccessTokenPayload build() {
        return new GitLabGroupServiceAccountsRotatePersonalAccessTokenPayload(expiresAt);
    }
}
