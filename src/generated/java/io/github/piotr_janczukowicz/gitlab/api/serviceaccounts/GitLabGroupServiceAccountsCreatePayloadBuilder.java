package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupServiceAccountsCreatePayloadBuilder {

    private String name;
    private String username;
    private String email;

    private GitLabGroupServiceAccountsCreatePayloadBuilder() {}

    public static GitLabGroupServiceAccountsCreatePayloadBuilder builder() {
        return new GitLabGroupServiceAccountsCreatePayloadBuilder();
    }

    public static GitLabGroupServiceAccountsCreatePayloadBuilder builder(final GitLabGroupServiceAccountsCreatePayload from) {
        return new GitLabGroupServiceAccountsCreatePayloadBuilder()
                .name(from.name())
                .username(from.username())
                .email(from.email());
    }

    public GitLabGroupServiceAccountsCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupServiceAccountsCreatePayloadBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabGroupServiceAccountsCreatePayloadBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitLabGroupServiceAccountsCreatePayload build() {
        return new GitLabGroupServiceAccountsCreatePayload(name, username, email);
    }
}
