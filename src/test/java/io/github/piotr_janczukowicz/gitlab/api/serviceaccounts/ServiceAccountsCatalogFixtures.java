package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

public final class ServiceAccountsCatalogFixtures {

    private ServiceAccountsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabGroupServiceAccountsCreatePayload groupServiceAccountsCreatePayload() {
        return GitLabGroupServiceAccountsCreatePayloadBuilder.builder()
                .name("name")
                .username("username")
                .email("email")
                .build();
    }

    public static GitLabGroupServiceAccountsCreatePersonalAccessTokenPayload
            groupServiceAccountsCreatePersonalAccessTokenPayload() {
        return GitLabGroupServiceAccountsCreatePersonalAccessTokenPayloadBuilder.builder()
                .name("My token")
                .description("A token used for k8s")
                .expiresAt(LocalDate.parse("2026-01-01"))
                .scopes(List.of(GitLabGroupServiceAccountsCreatePersonalAccessTokenScope.API))
                .build();
    }

    public static GitLabGroupServiceAccountsDeleteFilter groupServiceAccountsDeleteFilter() {
        return GitLabGroupServiceAccountsDeleteFilterBuilder.builder()
                .hardDelete(true)
                .build();
    }

    public static GitLabGroupServiceAccountsListFilter groupServiceAccountsListFilter() {
        return GitLabGroupServiceAccountsListFilterBuilder.builder()
                .orderBy(GitLabGroupServiceAccountsListOrderBy.ID)
                .sort(GitLabGroupServiceAccountsListSort.ASC)
                .build();
    }

    public static GitLabGroupServiceAccountsListPersonalAccessTokensFilter
            groupServiceAccountsListPersonalAccessTokensFilter() {
        return GitLabGroupServiceAccountsListPersonalAccessTokensFilterBuilder.builder()
                .revoked(true)
                .state(GitLabGroupServiceAccountsListPersonalAccessTokensState.ALL)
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

    public static GitLabGroupServiceAccountsRotatePersonalAccessTokenPayload
            groupServiceAccountsRotatePersonalAccessTokenPayload() {
        return GitLabGroupServiceAccountsRotatePersonalAccessTokenPayloadBuilder.builder()
                .expiresAt(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitLabGroupServiceAccountsUpdatePayload groupServiceAccountsUpdatePayload() {
        return GitLabGroupServiceAccountsUpdatePayloadBuilder.builder()
                .name("name")
                .username("username")
                .email("email")
                .build();
    }

    public static GitLabInstanceServiceAccountsCreatePayload instanceServiceAccountsCreatePayload() {
        return GitLabInstanceServiceAccountsCreatePayloadBuilder.builder()
                .name("name")
                .username("username")
                .email("email")
                .external(true)
                .build();
    }

    public static GitLabInstanceServiceAccountsListFilter instanceServiceAccountsListFilter() {
        return GitLabInstanceServiceAccountsListFilterBuilder.builder()
                .orderBy(GitLabInstanceServiceAccountsListOrderBy.ID)
                .sort(GitLabInstanceServiceAccountsListSort.ASC)
                .build();
    }

    public static GitLabInstanceServiceAccountsUpdatePayload instanceServiceAccountsUpdatePayload() {
        return GitLabInstanceServiceAccountsUpdatePayloadBuilder.builder()
                .name("name")
                .username("username")
                .email("email")
                .external(true)
                .build();
    }

    public static GitLabProjectServiceAccountsCreatePayload projectServiceAccountsCreatePayload() {
        return GitLabProjectServiceAccountsCreatePayloadBuilder.builder()
                .name("name")
                .username("username")
                .email("email")
                .build();
    }

    public static GitLabProjectServiceAccountsCreatePersonalAccessTokenPayload
            projectServiceAccountsCreatePersonalAccessTokenPayload() {
        return GitLabProjectServiceAccountsCreatePersonalAccessTokenPayloadBuilder.builder()
                .name("My token")
                .description("A token used for k8s")
                .expiresAt(LocalDate.parse("2026-01-01"))
                .scopes(List.of(GitLabProjectServiceAccountsCreatePersonalAccessTokenScope.API))
                .build();
    }

    public static GitLabProjectServiceAccountsDeleteFilter projectServiceAccountsDeleteFilter() {
        return GitLabProjectServiceAccountsDeleteFilterBuilder.builder()
                .hardDelete(true)
                .build();
    }

    public static GitLabProjectServiceAccountsListFilter projectServiceAccountsListFilter() {
        return GitLabProjectServiceAccountsListFilterBuilder.builder()
                .orderBy(GitLabProjectServiceAccountsListOrderBy.ID)
                .sort(GitLabProjectServiceAccountsListSort.ASC)
                .build();
    }

    public static GitLabProjectServiceAccountsListPersonalAccessTokensFilter
            projectServiceAccountsListPersonalAccessTokensFilter() {
        return GitLabProjectServiceAccountsListPersonalAccessTokensFilterBuilder.builder()
                .revoked(true)
                .state(GitLabProjectServiceAccountsListPersonalAccessTokensState.ALL)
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

    public static GitLabProjectServiceAccountsRotatePersonalAccessTokenPayload
            projectServiceAccountsRotatePersonalAccessTokenPayload() {
        return GitLabProjectServiceAccountsRotatePersonalAccessTokenPayloadBuilder.builder()
                .expiresAt(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitLabProjectServiceAccountsUpdatePayload projectServiceAccountsUpdatePayload() {
        return GitLabProjectServiceAccountsUpdatePayloadBuilder.builder()
                .name("name")
                .username("username")
                .email("email")
                .build();
    }

    public static GitLabServiceAccount serviceAccount() {
        return GitLabServiceAccountBuilder.builder()
                .id(3_000_000_000L)
                .username("admin")
                .publicEmail("john@example.com")
                .name("Administrator")
                .email("service_account@example.com")
                .unconfirmedEmail("updated_service_account@example.com")
                .external(true)
                .build();
    }
}
