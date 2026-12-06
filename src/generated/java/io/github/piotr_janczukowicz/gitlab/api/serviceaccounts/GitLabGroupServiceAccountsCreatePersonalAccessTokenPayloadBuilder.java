package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabGroupServiceAccountsCreatePersonalAccessTokenPayloadBuilder {

    private String name;
    private String description;
    private LocalDate expiresAt;
    private List<GitLabGroupServiceAccountsCreatePersonalAccessTokenScope> scopes;

    private GitLabGroupServiceAccountsCreatePersonalAccessTokenPayloadBuilder() {}

    public static GitLabGroupServiceAccountsCreatePersonalAccessTokenPayloadBuilder builder() {
        return new GitLabGroupServiceAccountsCreatePersonalAccessTokenPayloadBuilder();
    }

    public static GitLabGroupServiceAccountsCreatePersonalAccessTokenPayloadBuilder builder(final GitLabGroupServiceAccountsCreatePersonalAccessTokenPayload from) {
        return new GitLabGroupServiceAccountsCreatePersonalAccessTokenPayloadBuilder()
                .name(from.name())
                .description(from.description())
                .expiresAt(from.expiresAt())
                .scopes(from.scopes());
    }

    public GitLabGroupServiceAccountsCreatePersonalAccessTokenPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupServiceAccountsCreatePersonalAccessTokenPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabGroupServiceAccountsCreatePersonalAccessTokenPayloadBuilder expiresAt(final LocalDate expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabGroupServiceAccountsCreatePersonalAccessTokenPayloadBuilder scopes(final List<GitLabGroupServiceAccountsCreatePersonalAccessTokenScope> scopes) {
        this.scopes = scopes;
        return this;
    }

    public GitLabGroupServiceAccountsCreatePersonalAccessTokenPayload build() {
        return new GitLabGroupServiceAccountsCreatePersonalAccessTokenPayload(name, description, expiresAt, scopes);
    }
}
