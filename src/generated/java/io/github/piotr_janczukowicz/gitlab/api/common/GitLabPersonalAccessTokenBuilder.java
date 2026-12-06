package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabPersonalAccessTokenBuilder {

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
    private LocalDate expiresAt;

    private GitLabPersonalAccessTokenBuilder() {}

    public static GitLabPersonalAccessTokenBuilder builder() {
        return new GitLabPersonalAccessTokenBuilder();
    }

    public static GitLabPersonalAccessTokenBuilder builder(final GitLabPersonalAccessToken from) {
        return new GitLabPersonalAccessTokenBuilder()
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
                .expiresAt(from.expiresAt());
    }

    public GitLabPersonalAccessTokenBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabPersonalAccessTokenBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabPersonalAccessTokenBuilder revoked(final Boolean revoked) {
        this.revoked = revoked;
        return this;
    }

    public GitLabPersonalAccessTokenBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabPersonalAccessTokenBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabPersonalAccessTokenBuilder scopes(final List<String> scopes) {
        this.scopes = scopes;
        return this;
    }

    public GitLabPersonalAccessTokenBuilder userId(final Long userId) {
        this.userId = userId;
        return this;
    }

    public GitLabPersonalAccessTokenBuilder lastUsedAt(final Instant lastUsedAt) {
        this.lastUsedAt = lastUsedAt;
        return this;
    }

    public GitLabPersonalAccessTokenBuilder lastUsedIps(final List<String> lastUsedIps) {
        this.lastUsedIps = lastUsedIps;
        return this;
    }

    public GitLabPersonalAccessTokenBuilder granularScopes(final List<GitLabGranularScope> granularScopes) {
        this.granularScopes = granularScopes;
        return this;
    }

    public GitLabPersonalAccessTokenBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabPersonalAccessTokenBuilder granular(final Boolean granular) {
        this.granular = granular;
        return this;
    }

    public GitLabPersonalAccessTokenBuilder expiresAt(final LocalDate expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabPersonalAccessToken build() {
        return new GitLabPersonalAccessToken(id, name, revoked, createdAt, description, scopes, userId, lastUsedAt, lastUsedIps, granularScopes, active, granular, expiresAt);
    }
}
