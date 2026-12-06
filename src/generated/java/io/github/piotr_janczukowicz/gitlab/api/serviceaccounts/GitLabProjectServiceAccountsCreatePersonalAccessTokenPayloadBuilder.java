package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabProjectServiceAccountsCreatePersonalAccessTokenPayloadBuilder {

    private String name;
    private String description;
    private LocalDate expiresAt;
    private List<GitLabProjectServiceAccountsCreatePersonalAccessTokenScope> scopes;

    private GitLabProjectServiceAccountsCreatePersonalAccessTokenPayloadBuilder() {}

    public static GitLabProjectServiceAccountsCreatePersonalAccessTokenPayloadBuilder builder() {
        return new GitLabProjectServiceAccountsCreatePersonalAccessTokenPayloadBuilder();
    }

    public static GitLabProjectServiceAccountsCreatePersonalAccessTokenPayloadBuilder builder(final GitLabProjectServiceAccountsCreatePersonalAccessTokenPayload from) {
        return new GitLabProjectServiceAccountsCreatePersonalAccessTokenPayloadBuilder()
                .name(from.name())
                .description(from.description())
                .expiresAt(from.expiresAt())
                .scopes(from.scopes());
    }

    public GitLabProjectServiceAccountsCreatePersonalAccessTokenPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectServiceAccountsCreatePersonalAccessTokenPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectServiceAccountsCreatePersonalAccessTokenPayloadBuilder expiresAt(final LocalDate expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabProjectServiceAccountsCreatePersonalAccessTokenPayloadBuilder scopes(final List<GitLabProjectServiceAccountsCreatePersonalAccessTokenScope> scopes) {
        this.scopes = scopes;
        return this;
    }

    public GitLabProjectServiceAccountsCreatePersonalAccessTokenPayload build() {
        return new GitLabProjectServiceAccountsCreatePersonalAccessTokenPayload(name, description, expiresAt, scopes);
    }
}
