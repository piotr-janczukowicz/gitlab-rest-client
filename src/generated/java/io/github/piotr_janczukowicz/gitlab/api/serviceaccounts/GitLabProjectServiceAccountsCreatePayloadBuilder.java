package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectServiceAccountsCreatePayloadBuilder {

    private String name;
    private String username;
    private String email;

    private GitLabProjectServiceAccountsCreatePayloadBuilder() {}

    public static GitLabProjectServiceAccountsCreatePayloadBuilder builder() {
        return new GitLabProjectServiceAccountsCreatePayloadBuilder();
    }

    public static GitLabProjectServiceAccountsCreatePayloadBuilder builder(final GitLabProjectServiceAccountsCreatePayload from) {
        return new GitLabProjectServiceAccountsCreatePayloadBuilder()
                .name(from.name())
                .username(from.username())
                .email(from.email());
    }

    public GitLabProjectServiceAccountsCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectServiceAccountsCreatePayloadBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabProjectServiceAccountsCreatePayloadBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitLabProjectServiceAccountsCreatePayload build() {
        return new GitLabProjectServiceAccountsCreatePayload(name, username, email);
    }
}
