package io.github.piotr_janczukowicz.gitlab.api.accesstokens;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAccessLevel;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabProjectAccessTokensCreatePayloadBuilder {

    private String name;
    private String description;
    private LocalDate expiresAt;
    private List<GitLabAccessTokenScope> scopes;
    private GitLabAccessLevel accessLevel;

    private GitLabProjectAccessTokensCreatePayloadBuilder() {}

    public static GitLabProjectAccessTokensCreatePayloadBuilder builder() {
        return new GitLabProjectAccessTokensCreatePayloadBuilder();
    }

    public static GitLabProjectAccessTokensCreatePayloadBuilder builder(final GitLabProjectAccessTokensCreatePayload from) {
        return new GitLabProjectAccessTokensCreatePayloadBuilder()
                .name(from.name())
                .description(from.description())
                .expiresAt(from.expiresAt())
                .scopes(from.scopes())
                .accessLevel(from.accessLevel());
    }

    public GitLabProjectAccessTokensCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectAccessTokensCreatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectAccessTokensCreatePayloadBuilder expiresAt(final LocalDate expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabProjectAccessTokensCreatePayloadBuilder scopes(final List<GitLabAccessTokenScope> scopes) {
        this.scopes = scopes;
        return this;
    }

    public GitLabProjectAccessTokensCreatePayloadBuilder accessLevel(final GitLabAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabProjectAccessTokensCreatePayload build() {
        return new GitLabProjectAccessTokensCreatePayload(name, description, expiresAt, scopes, accessLevel);
    }
}
