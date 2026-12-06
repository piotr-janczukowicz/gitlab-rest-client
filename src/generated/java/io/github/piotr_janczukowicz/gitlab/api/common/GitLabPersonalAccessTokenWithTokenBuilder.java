package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabPersonalAccessTokenWithTokenBuilder {

    private Long id;
    private String name;
    private Boolean revoked;
    private Instant createdAt;
    private String description;
    private List<String> scopes;
    private Long userId;
    private Instant lastUsedAt;
    private List<String> lastUsedIps;
    private List<GitLabGranularScope> granularScopes;
    private Boolean active;
    private Boolean granular;
    private Instant expiresAt;
    private String token;

    private GitLabPersonalAccessTokenWithTokenBuilder() {}

    public static GitLabPersonalAccessTokenWithTokenBuilder builder() {
        return new GitLabPersonalAccessTokenWithTokenBuilder();
    }

    public static GitLabPersonalAccessTokenWithTokenBuilder builder(final GitLabPersonalAccessTokenWithToken from) {
        return new GitLabPersonalAccessTokenWithTokenBuilder()
                .id(from.id())
                .name(from.name())
                .revoked(from.revoked())
                .createdAt(from.createdAt())
                .description(from.description())
                .scopes(from.scopes())
                .userId(from.userId())
                .lastUsedAt(from.lastUsedAt())
                .lastUsedIps(from.lastUsedIps())
                .granularScopes(from.granularScopes())
                .active(from.active())
                .granular(from.granular())
                .expiresAt(from.expiresAt())
                .token(from.token());
    }

    public GitLabPersonalAccessTokenWithTokenBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabPersonalAccessTokenWithTokenBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabPersonalAccessTokenWithTokenBuilder revoked(final Boolean revoked) {
        this.revoked = revoked;
        return this;
    }

    public GitLabPersonalAccessTokenWithTokenBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabPersonalAccessTokenWithTokenBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabPersonalAccessTokenWithTokenBuilder scopes(final List<String> scopes) {
        this.scopes = scopes;
        return this;
    }

    public GitLabPersonalAccessTokenWithTokenBuilder userId(final Long userId) {
        this.userId = userId;
        return this;
    }

    public GitLabPersonalAccessTokenWithTokenBuilder lastUsedAt(final Instant lastUsedAt) {
        this.lastUsedAt = lastUsedAt;
        return this;
    }

    public GitLabPersonalAccessTokenWithTokenBuilder lastUsedIps(final List<String> lastUsedIps) {
        this.lastUsedIps = lastUsedIps;
        return this;
    }

    public GitLabPersonalAccessTokenWithTokenBuilder granularScopes(final List<GitLabGranularScope> granularScopes) {
        this.granularScopes = granularScopes;
        return this;
    }

    public GitLabPersonalAccessTokenWithTokenBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabPersonalAccessTokenWithTokenBuilder granular(final Boolean granular) {
        this.granular = granular;
        return this;
    }

    public GitLabPersonalAccessTokenWithTokenBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabPersonalAccessTokenWithTokenBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabPersonalAccessTokenWithToken build() {
        return new GitLabPersonalAccessTokenWithToken(id, name, revoked, createdAt, description, scopes, userId, lastUsedAt, lastUsedIps, granularScopes, active, granular, expiresAt, token);
    }
}
