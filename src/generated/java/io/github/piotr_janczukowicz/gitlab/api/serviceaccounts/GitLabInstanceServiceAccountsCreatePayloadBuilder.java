package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceServiceAccountsCreatePayloadBuilder {

    private String name;
    private String username;
    private String email;
    private Boolean external;

    private GitLabInstanceServiceAccountsCreatePayloadBuilder() {}

    public static GitLabInstanceServiceAccountsCreatePayloadBuilder builder() {
        return new GitLabInstanceServiceAccountsCreatePayloadBuilder();
    }

    public static GitLabInstanceServiceAccountsCreatePayloadBuilder builder(final GitLabInstanceServiceAccountsCreatePayload from) {
        return new GitLabInstanceServiceAccountsCreatePayloadBuilder()
                .name(from.name())
                .username(from.username())
                .email(from.email())
                .external(from.external());
    }

    public GitLabInstanceServiceAccountsCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabInstanceServiceAccountsCreatePayloadBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabInstanceServiceAccountsCreatePayloadBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitLabInstanceServiceAccountsCreatePayloadBuilder external(final Boolean external) {
        this.external = external;
        return this;
    }

    public GitLabInstanceServiceAccountsCreatePayload build() {
        return new GitLabInstanceServiceAccountsCreatePayload(name, username, email, external);
    }
}
