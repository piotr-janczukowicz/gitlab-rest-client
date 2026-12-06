package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupServiceAccountsUpdatePayloadBuilder {

    private String name;
    private String username;
    private String email;

    private GitLabGroupServiceAccountsUpdatePayloadBuilder() {}

    public static GitLabGroupServiceAccountsUpdatePayloadBuilder builder() {
        return new GitLabGroupServiceAccountsUpdatePayloadBuilder();
    }

    public static GitLabGroupServiceAccountsUpdatePayloadBuilder builder(final GitLabGroupServiceAccountsUpdatePayload from) {
        return new GitLabGroupServiceAccountsUpdatePayloadBuilder()
                .name(from.name())
                .username(from.username())
                .email(from.email());
    }

    public GitLabGroupServiceAccountsUpdatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupServiceAccountsUpdatePayloadBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabGroupServiceAccountsUpdatePayloadBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitLabGroupServiceAccountsUpdatePayload build() {
        return new GitLabGroupServiceAccountsUpdatePayload(name, username, email);
    }
}
