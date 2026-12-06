package io.github.piotr_janczukowicz.gitlab.api.accesstokens;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAccessLevel;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabGroupAccessTokensCreatePayloadBuilder {

    private String name;
    private String description;
    private LocalDate expiresAt;
    private List<GitLabAccessTokenScope> scopes;
    private GitLabAccessLevel accessLevel;

    private GitLabGroupAccessTokensCreatePayloadBuilder() {}

    public static GitLabGroupAccessTokensCreatePayloadBuilder builder() {
        return new GitLabGroupAccessTokensCreatePayloadBuilder();
    }

    public static GitLabGroupAccessTokensCreatePayloadBuilder builder(final GitLabGroupAccessTokensCreatePayload from) {
        return new GitLabGroupAccessTokensCreatePayloadBuilder()
                .name(from.name())
                .description(from.description())
                .expiresAt(from.expiresAt())
                .scopes(from.scopes())
                .accessLevel(from.accessLevel());
    }

    public GitLabGroupAccessTokensCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupAccessTokensCreatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabGroupAccessTokensCreatePayloadBuilder expiresAt(final LocalDate expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabGroupAccessTokensCreatePayloadBuilder scopes(final List<GitLabAccessTokenScope> scopes) {
        this.scopes = scopes;
        return this;
    }

    public GitLabGroupAccessTokensCreatePayloadBuilder accessLevel(final GitLabAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabGroupAccessTokensCreatePayload build() {
        return new GitLabGroupAccessTokensCreatePayload(name, description, expiresAt, scopes, accessLevel);
    }
}
