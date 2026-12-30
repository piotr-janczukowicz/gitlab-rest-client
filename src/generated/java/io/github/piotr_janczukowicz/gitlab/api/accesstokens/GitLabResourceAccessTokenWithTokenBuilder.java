package io.github.piotr_janczukowicz.gitlab.api.accesstokens;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAccessLevel;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabGranularScope;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabResourceAccessTokenWithTokenBuilder {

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
    private GitLabResourceAccessTokenWithTokenResourceType resourceType;
    private Long resourceId;
    private String token;

    private GitLabResourceAccessTokenWithTokenBuilder() {}

    public static GitLabResourceAccessTokenWithTokenBuilder builder() {
        return new GitLabResourceAccessTokenWithTokenBuilder();
    }

    public static GitLabResourceAccessTokenWithTokenBuilder builder(final GitLabResourceAccessTokenWithToken from) {
        return new GitLabResourceAccessTokenWithTokenBuilder()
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
                .resourceId(from.resourceId())
                .token(from.token());
    }

    public GitLabResourceAccessTokenWithTokenBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabResourceAccessTokenWithTokenBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabResourceAccessTokenWithTokenBuilder revoked(final Boolean revoked) {
        this.revoked = revoked;
        return this;
    }

    public GitLabResourceAccessTokenWithTokenBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabResourceAccessTokenWithTokenBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabResourceAccessTokenWithTokenBuilder scopes(final List<String> scopes) {
        this.scopes = scopes;
        return this;
    }

    public GitLabResourceAccessTokenWithTokenBuilder userId(final Long userId) {
        this.userId = userId;
        return this;
    }

    public GitLabResourceAccessTokenWithTokenBuilder lastUsedAt(final Instant lastUsedAt) {
        this.lastUsedAt = lastUsedAt;
        return this;
    }

    public GitLabResourceAccessTokenWithTokenBuilder lastUsedIps(final List<String> lastUsedIps) {
        this.lastUsedIps = lastUsedIps;
        return this;
    }

    public GitLabResourceAccessTokenWithTokenBuilder granularScopes(final List<GitLabGranularScope> granularScopes) {
        this.granularScopes = granularScopes;
        return this;
    }

    public GitLabResourceAccessTokenWithTokenBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabResourceAccessTokenWithTokenBuilder granular(final Boolean granular) {
        this.granular = granular;
        return this;
    }

    public GitLabResourceAccessTokenWithTokenBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabResourceAccessTokenWithTokenBuilder accessLevel(final GitLabAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabResourceAccessTokenWithTokenBuilder role(final String role) {
        this.role = role;
        return this;
    }

    public GitLabResourceAccessTokenWithTokenBuilder resourceType(final GitLabResourceAccessTokenWithTokenResourceType resourceType) {
        this.resourceType = resourceType;
        return this;
    }

    public GitLabResourceAccessTokenWithTokenBuilder resourceId(final Long resourceId) {
        this.resourceId = resourceId;
        return this;
    }

    public GitLabResourceAccessTokenWithTokenBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabResourceAccessTokenWithToken build() {
        return new GitLabResourceAccessTokenWithToken(id, name, revoked, createdAt, description, scopes, userId, lastUsedAt, lastUsedIps, granularScopes, active, granular, expiresAt, accessLevel, role, resourceType, resourceId, token);
    }
}
