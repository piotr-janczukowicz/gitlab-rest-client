package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectServiceAccountsUpdatePayloadBuilder {

    private String name;
    private String username;
    private String email;

    private GitLabProjectServiceAccountsUpdatePayloadBuilder() {}

    public static GitLabProjectServiceAccountsUpdatePayloadBuilder builder() {
        return new GitLabProjectServiceAccountsUpdatePayloadBuilder();
    }

    public static GitLabProjectServiceAccountsUpdatePayloadBuilder builder(final GitLabProjectServiceAccountsUpdatePayload from) {
        return new GitLabProjectServiceAccountsUpdatePayloadBuilder()
                .name(from.name())
                .username(from.username())
                .email(from.email());
    }

    public GitLabProjectServiceAccountsUpdatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectServiceAccountsUpdatePayloadBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabProjectServiceAccountsUpdatePayloadBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitLabProjectServiceAccountsUpdatePayload build() {
        return new GitLabProjectServiceAccountsUpdatePayload(name, username, email);
    }
}
