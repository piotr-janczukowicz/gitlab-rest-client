package io.github.piotr_janczukowicz.gitlab.api.deploytokens;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabDeployTokenWithTokenBuilder {

    private Long id;
    private String name;
    private String username;
    private Instant expiresAt;
    private List<String> scopes;
    private Boolean revoked;
    private Boolean expired;
    private String token;

    private GitLabDeployTokenWithTokenBuilder() {}

    public static GitLabDeployTokenWithTokenBuilder builder() {
        return new GitLabDeployTokenWithTokenBuilder();
    }

    public static GitLabDeployTokenWithTokenBuilder builder(final GitLabDeployTokenWithToken from) {
        return new GitLabDeployTokenWithTokenBuilder()
                .id(from.id())
                .name(from.name())
                .username(from.username())
                .expiresAt(from.expiresAt())
                .scopes(from.scopes())
                .revoked(from.revoked())
                .expired(from.expired())
                .token(from.token());
    }

    public GitLabDeployTokenWithTokenBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabDeployTokenWithTokenBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabDeployTokenWithTokenBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabDeployTokenWithTokenBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabDeployTokenWithTokenBuilder scopes(final List<String> scopes) {
        this.scopes = scopes;
        return this;
    }

    public GitLabDeployTokenWithTokenBuilder revoked(final Boolean revoked) {
        this.revoked = revoked;
        return this;
    }

    public GitLabDeployTokenWithTokenBuilder expired(final Boolean expired) {
        this.expired = expired;
        return this;
    }

    public GitLabDeployTokenWithTokenBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabDeployTokenWithToken build() {
        return new GitLabDeployTokenWithToken(id, name, username, expiresAt, scopes, revoked, expired, token);
    }
}
