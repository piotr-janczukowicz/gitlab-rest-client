package io.github.piotr_janczukowicz.gitlab.api.accesstokens;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAccessLevel;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

public final class AccessTokensCatalogFixtures {

    private AccessTokensCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabGroupAccessTokensCreatePayload groupAccessTokensCreatePayload() {
        return GitLabGroupAccessTokensCreatePayloadBuilder.builder()
                .name("My token")
                .description("A token used for k8s")
                .expiresAt(LocalDate.parse("2026-01-01"))
                .scopes(List.of(GitLabAccessTokenScope.API))
                .accessLevel(GitLabAccessLevel.GUEST)
                .build();
    }

    public static GitLabGroupAccessTokensListFilter groupAccessTokensListFilter() {
        return GitLabGroupAccessTokensListFilterBuilder.builder()
                .revoked(true)
                .state(GitLabGroupAccessTokensListState.ALL)
                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .lastUsedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .lastUsedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .expiresBefore(LocalDate.parse("2026-01-01"))
                .expiresAfter(LocalDate.parse("2026-01-01"))
                .search("search")
                .sort("sort")
                .build();
    }

    public static GitLabGroupAccessTokensRotatePayload groupAccessTokensRotatePayload() {
        return GitLabGroupAccessTokensRotatePayloadBuilder.builder()
                .expiresAt(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitLabGroupAccessTokensRotateSelfPayload groupAccessTokensRotateSelfPayload() {
        return GitLabGroupAccessTokensRotateSelfPayloadBuilder.builder()
                .expiresAt(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitLabProjectAccessTokensCreatePayload projectAccessTokensCreatePayload() {
        return GitLabProjectAccessTokensCreatePayloadBuilder.builder()
                .name("My token")
                .description("A token used for k8s")
                .expiresAt(LocalDate.parse("2026-01-01"))
                .scopes(List.of(GitLabAccessTokenScope.API))
                .accessLevel(GitLabAccessLevel.GUEST)
                .build();
    }

    public static GitLabProjectAccessTokensListFilter projectAccessTokensListFilter() {
        return GitLabProjectAccessTokensListFilterBuilder.builder()
                .revoked(true)
                .state(GitLabProjectAccessTokensListState.ALL)
                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .lastUsedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .lastUsedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .expiresBefore(LocalDate.parse("2026-01-01"))
                .expiresAfter(LocalDate.parse("2026-01-01"))
                .search("search")
                .sort("sort")
                .build();
    }

    public static GitLabProjectAccessTokensRotatePayload projectAccessTokensRotatePayload() {
        return GitLabProjectAccessTokensRotatePayloadBuilder.builder()
                .expiresAt(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitLabProjectAccessTokensRotateSelfPayload projectAccessTokensRotateSelfPayload() {
        return GitLabProjectAccessTokensRotateSelfPayloadBuilder.builder()
                .expiresAt(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitLabResourceAccessTokenWithToken resourceAccessTokenWithToken() {
        return GitLabResourceAccessTokenWithTokenBuilder.builder()
                .id(3_000_000_000L)
                .name("John Doe")
                .revoked(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .description("Token to manage api")
                .scopes(List.of("api"))
                .userId(3_000_000_000L)
                .lastUsedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .lastUsedIps(List.of("127.0.0.1"))
                .granularScopes(List.of(CommonCatalogFixtures.granularScope()))
                .active(true)
                .granular(true)
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .accessLevel(GitLabAccessLevel.GUEST)
                .role("Maintainer")
                .resourceType(GitLabResourceAccessTokenWithTokenResourceType.PROJECT)
                .resourceId(3_000_000_000L)
                .token("glpat-<example-token>")
                .build();
    }
}
