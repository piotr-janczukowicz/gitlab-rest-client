package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceServiceAccountsUpdatePayloadBuilder {

    private String name;
    private String username;
    private String email;
    private Boolean external;

    private GitLabInstanceServiceAccountsUpdatePayloadBuilder() {}

    public static GitLabInstanceServiceAccountsUpdatePayloadBuilder builder() {
        return new GitLabInstanceServiceAccountsUpdatePayloadBuilder();
    }

    public static GitLabInstanceServiceAccountsUpdatePayloadBuilder builder(final GitLabInstanceServiceAccountsUpdatePayload from) {
        return new GitLabInstanceServiceAccountsUpdatePayloadBuilder()
                .name(from.name())
                .username(from.username())
                .email(from.email())
                .external(from.external());
    }

    public GitLabInstanceServiceAccountsUpdatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabInstanceServiceAccountsUpdatePayloadBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabInstanceServiceAccountsUpdatePayloadBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitLabInstanceServiceAccountsUpdatePayloadBuilder external(final Boolean external) {
        this.external = external;
        return this;
    }

    public GitLabInstanceServiceAccountsUpdatePayload build() {
        return new GitLabInstanceServiceAccountsUpdatePayload(name, username, email, external);
    }
}
