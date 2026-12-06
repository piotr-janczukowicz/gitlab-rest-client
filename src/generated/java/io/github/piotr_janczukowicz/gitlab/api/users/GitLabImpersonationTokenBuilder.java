package io.github.piotr_janczukowicz.gitlab.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabGranularScope;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabImpersonationTokenBuilder {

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

    private GitLabImpersonationTokenBuilder() {}

    public static GitLabImpersonationTokenBuilder builder() {
        return new GitLabImpersonationTokenBuilder();
    }

    public static GitLabImpersonationTokenBuilder builder(final GitLabImpersonationToken from) {
        return new GitLabImpersonationTokenBuilder()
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
                .impersonation(from.impersonation());
    }

    public GitLabImpersonationTokenBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabImpersonationTokenBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabImpersonationTokenBuilder revoked(final Boolean revoked) {
        this.revoked = revoked;
        return this;
    }

    public GitLabImpersonationTokenBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabImpersonationTokenBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabImpersonationTokenBuilder scopes(final List<String> scopes) {
        this.scopes = scopes;
        return this;
    }

    public GitLabImpersonationTokenBuilder userId(final Long userId) {
        this.userId = userId;
        return this;
    }

    public GitLabImpersonationTokenBuilder lastUsedAt(final Instant lastUsedAt) {
        this.lastUsedAt = lastUsedAt;
        return this;
    }

    public GitLabImpersonationTokenBuilder lastUsedIps(final List<String> lastUsedIps) {
        this.lastUsedIps = lastUsedIps;
        return this;
    }

    public GitLabImpersonationTokenBuilder granularScopes(final List<GitLabGranularScope> granularScopes) {
        this.granularScopes = granularScopes;
        return this;
    }

    public GitLabImpersonationTokenBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabImpersonationTokenBuilder granular(final Boolean granular) {
        this.granular = granular;
        return this;
    }

    public GitLabImpersonationTokenBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabImpersonationTokenBuilder impersonation(final Boolean impersonation) {
        this.impersonation = impersonation;
        return this;
    }

    public GitLabImpersonationToken build() {
        return new GitLabImpersonationToken(id, name, revoked, createdAt, description, scopes, userId, lastUsedAt, lastUsedIps, granularScopes, active, granular, expiresAt, impersonation);
    }
}
