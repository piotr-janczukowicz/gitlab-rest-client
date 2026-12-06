package io.github.piotr_janczukowicz.gitlab.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabGranularScope;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabImpersonationTokenWithTokenBuilder {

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
    private Boolean impersonation;
    private String token;

    private GitLabImpersonationTokenWithTokenBuilder() {}

    public static GitLabImpersonationTokenWithTokenBuilder builder() {
        return new GitLabImpersonationTokenWithTokenBuilder();
    }

    public static GitLabImpersonationTokenWithTokenBuilder builder(final GitLabImpersonationTokenWithToken from) {
        return new GitLabImpersonationTokenWithTokenBuilder()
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
                .impersonation(from.impersonation())
                .token(from.token());
    }

    public GitLabImpersonationTokenWithTokenBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabImpersonationTokenWithTokenBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabImpersonationTokenWithTokenBuilder revoked(final Boolean revoked) {
        this.revoked = revoked;
        return this;
    }

    public GitLabImpersonationTokenWithTokenBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabImpersonationTokenWithTokenBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabImpersonationTokenWithTokenBuilder scopes(final List<String> scopes) {
        this.scopes = scopes;
        return this;
    }

    public GitLabImpersonationTokenWithTokenBuilder userId(final Long userId) {
        this.userId = userId;
        return this;
    }

    public GitLabImpersonationTokenWithTokenBuilder lastUsedAt(final Instant lastUsedAt) {
        this.lastUsedAt = lastUsedAt;
        return this;
    }

    public GitLabImpersonationTokenWithTokenBuilder lastUsedIps(final List<String> lastUsedIps) {
        this.lastUsedIps = lastUsedIps;
        return this;
    }

    public GitLabImpersonationTokenWithTokenBuilder granularScopes(final List<GitLabGranularScope> granularScopes) {
        this.granularScopes = granularScopes;
        return this;
    }

    public GitLabImpersonationTokenWithTokenBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabImpersonationTokenWithTokenBuilder granular(final Boolean granular) {
        this.granular = granular;
        return this;
    }

    public GitLabImpersonationTokenWithTokenBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabImpersonationTokenWithTokenBuilder impersonation(final Boolean impersonation) {
        this.impersonation = impersonation;
        return this;
    }

    public GitLabImpersonationTokenWithTokenBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabImpersonationTokenWithToken build() {
        return new GitLabImpersonationTokenWithToken(id, name, revoked, createdAt, description, scopes, userId, lastUsedAt, lastUsedIps, granularScopes, active, granular, expiresAt, impersonation, token);
    }
}
