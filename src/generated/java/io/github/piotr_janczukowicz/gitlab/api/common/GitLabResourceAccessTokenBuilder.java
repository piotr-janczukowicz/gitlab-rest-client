package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabResourceAccessTokenBuilder {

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
    private GitLabAccessLevel accessLevel;
    private String role;
    private GitLabResourceAccessTokenResourceType resourceType;
    private Long resourceId;

    private GitLabResourceAccessTokenBuilder() {}

    public static GitLabResourceAccessTokenBuilder builder() {
        return new GitLabResourceAccessTokenBuilder();
    }

    public static GitLabResourceAccessTokenBuilder builder(final GitLabResourceAccessToken from) {
        return new GitLabResourceAccessTokenBuilder()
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
                .accessLevel(from.accessLevel())
                .role(from.role())
                .resourceType(from.resourceType())
                .resourceId(from.resourceId());
    }

    public GitLabResourceAccessTokenBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabResourceAccessTokenBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabResourceAccessTokenBuilder revoked(final Boolean revoked) {
        this.revoked = revoked;
        return this;
    }

    public GitLabResourceAccessTokenBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabResourceAccessTokenBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabResourceAccessTokenBuilder scopes(final List<String> scopes) {
        this.scopes = scopes;
        return this;
    }

    public GitLabResourceAccessTokenBuilder userId(final Long userId) {
        this.userId = userId;
        return this;
    }

    public GitLabResourceAccessTokenBuilder lastUsedAt(final Instant lastUsedAt) {
        this.lastUsedAt = lastUsedAt;
        return this;
    }

    public GitLabResourceAccessTokenBuilder lastUsedIps(final List<String> lastUsedIps) {
        this.lastUsedIps = lastUsedIps;
        return this;
    }

    public GitLabResourceAccessTokenBuilder granularScopes(final List<GitLabGranularScope> granularScopes) {
        this.granularScopes = granularScopes;
        return this;
    }

    public GitLabResourceAccessTokenBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabResourceAccessTokenBuilder granular(final Boolean granular) {
        this.granular = granular;
        return this;
    }

    public GitLabResourceAccessTokenBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabResourceAccessTokenBuilder accessLevel(final GitLabAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabResourceAccessTokenBuilder role(final String role) {
        this.role = role;
        return this;
    }

    public GitLabResourceAccessTokenBuilder resourceType(final GitLabResourceAccessTokenResourceType resourceType) {
        this.resourceType = resourceType;
        return this;
    }

    public GitLabResourceAccessTokenBuilder resourceId(final Long resourceId) {
        this.resourceId = resourceId;
        return this;
    }

    public GitLabResourceAccessToken build() {
        return new GitLabResourceAccessToken(id, name, revoked, createdAt, description, scopes, userId, lastUsedAt, lastUsedIps, granularScopes, active, granular, expiresAt, accessLevel, role, resourceType, resourceId);
    }
}
