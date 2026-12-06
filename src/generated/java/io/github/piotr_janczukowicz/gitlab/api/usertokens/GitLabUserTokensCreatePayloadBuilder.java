package io.github.piotr_janczukowicz.gitlab.api.usertokens;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabUserTokensCreatePayloadBuilder {

    private String name;
    private String description;
    private LocalDate expiresAt;
    private List<GitLabUserTokensCreateScope> scopes;
    private List<GitLabUserTokensCreateGranularScope> granularScopes;

    private GitLabUserTokensCreatePayloadBuilder() {}

    public static GitLabUserTokensCreatePayloadBuilder builder() {
        return new GitLabUserTokensCreatePayloadBuilder();
    }

    public static GitLabUserTokensCreatePayloadBuilder builder(final GitLabUserTokensCreatePayload from) {
        return new GitLabUserTokensCreatePayloadBuilder()
                .name(from.name())
                .description(from.description())
                .expiresAt(from.expiresAt())
                .scopes(from.scopes())
                .granularScopes(from.granularScopes());
    }

    public GitLabUserTokensCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabUserTokensCreatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabUserTokensCreatePayloadBuilder expiresAt(final LocalDate expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabUserTokensCreatePayloadBuilder scopes(final List<GitLabUserTokensCreateScope> scopes) {
        this.scopes = scopes;
        return this;
    }

    public GitLabUserTokensCreatePayloadBuilder granularScopes(final List<GitLabUserTokensCreateGranularScope> granularScopes) {
        this.granularScopes = granularScopes;
        return this;
    }

    public GitLabUserTokensCreatePayload build() {
        return new GitLabUserTokensCreatePayload(name, description, expiresAt, scopes, granularScopes);
    }
}
