package io.github.piotr_janczukowicz.gitlab.api.deploytokens;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabDeployTokenBuilder {

    private Long id;
    private String name;
    private String username;
    private Instant expiresAt;
    private List<String> scopes;
    private Boolean revoked;
    private Boolean expired;

    private GitLabDeployTokenBuilder() {}

    public static GitLabDeployTokenBuilder builder() {
        return new GitLabDeployTokenBuilder();
    }

    public static GitLabDeployTokenBuilder builder(final GitLabDeployToken from) {
        return new GitLabDeployTokenBuilder()
                .id(from.id())
                .name(from.name())
                .username(from.username())
                .expiresAt(from.expiresAt())
                .scopes(from.scopes())
                .revoked(from.revoked())
                .expired(from.expired());
    }

    public GitLabDeployTokenBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabDeployTokenBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabDeployTokenBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabDeployTokenBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabDeployTokenBuilder scopes(final List<String> scopes) {
        this.scopes = scopes;
        return this;
    }

    public GitLabDeployTokenBuilder revoked(final Boolean revoked) {
        this.revoked = revoked;
        return this;
    }

    public GitLabDeployTokenBuilder expired(final Boolean expired) {
        this.expired = expired;
        return this;
    }

    public GitLabDeployToken build() {
        return new GitLabDeployToken(id, name, username, expiresAt, scopes, revoked, expired);
    }
}
