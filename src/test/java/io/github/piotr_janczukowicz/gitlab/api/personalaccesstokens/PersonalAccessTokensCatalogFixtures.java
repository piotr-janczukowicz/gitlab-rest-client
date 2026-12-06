package io.github.piotr_janczukowicz.gitlab.api.personalaccesstokens;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

public final class PersonalAccessTokensCatalogFixtures {

    private PersonalAccessTokensCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabGroupAssociationDetails groupAssociationDetails() {
        return GitLabGroupAssociationDetailsBuilder.builder()
                .id(3_000_000_000L)
                .webUrl("http://gitlab.example.com/groups/diaspora")
                .name("Diaspora")
                .parentId(3_000_000_000L)
                .organizationId(3_000_000_000L)
                .accessLevels(1)
                .visibility("public")
                .build();
    }

    public static GitLabPersonalAccessTokenAssociations personalAccessTokenAssociations() {
        return GitLabPersonalAccessTokenAssociationsBuilder.builder()
                .groups(List.of(groupAssociationDetails()))
                .projects(List.of(projectAssociationDetails()))
                .build();
    }

    public static GitLabPersonalAccessTokenCreateGranularScope personalAccessTokenCreateGranularScope() {
        return GitLabPersonalAccessTokenCreateGranularScopeBuilder.builder()
                .access(GitLabPersonalAccessTokenCreateGranularScopeAccess.PERSONAL_PROJECTS)
                .permissions(List.of("permission"))
                .projectIds(List.of(3_000_000_000L))
                .groupIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitLabPersonalAccessTokenCreatePayload personalAccessTokenCreatePayload() {
        return GitLabPersonalAccessTokenCreatePayloadBuilder.builder()
                .name("My token")
                .description("A token used for k8s")
                .expiresAt(LocalDate.parse("2026-01-01"))
                .granularScopes(List.of(personalAccessTokenCreateGranularScope()))
                .build();
    }

    public static GitLabPersonalAccessTokensGetSelfAssociationsFilter personalAccessTokensGetSelfAssociationsFilter() {
        return GitLabPersonalAccessTokensGetSelfAssociationsFilterBuilder.builder()
                .minAccessLevel(GitLabPersonalAccessTokensGetSelfAssociationsMinAccessLevel.GUEST)
                .build();
    }

    public static GitLabPersonalAccessTokensListFilter personalAccessTokensListFilter() {
        return GitLabPersonalAccessTokensListFilterBuilder.builder()
                .userId(3_000_000_000L)
                .revoked(true)
                .state(GitLabPersonalAccessTokensListState.ALL)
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

    public static GitLabPersonalAccessTokensRotatePayload personalAccessTokensRotatePayload() {
        return GitLabPersonalAccessTokensRotatePayloadBuilder.builder()
                .expiresAt(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitLabPersonalAccessTokensRotateSelfPayload personalAccessTokensRotateSelfPayload() {
        return GitLabPersonalAccessTokensRotateSelfPayloadBuilder.builder()
                .expiresAt(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitLabProjectAssociationDetails projectAssociationDetails() {
        return GitLabProjectAssociationDetailsBuilder.builder()
                .id(3_000_000_000L)
                .description("desc")
                .name("project1")
                .nameWithNamespace("John Doe / project1")
                .path("project1")
                .pathWithNamespace("namespace1/project1")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .accessLevels(projectAssociationDetailsAccessLevels())
                .visibility("public")
                .webUrl("https://gitlab.example.com/gitlab/gitlab")
                .namespace(CommonCatalogFixtures.namespaceBasic())
                .build();
    }

    public static GitLabProjectAssociationDetailsAccessLevels projectAssociationDetailsAccessLevels() {
        return GitLabProjectAssociationDetailsAccessLevelsBuilder.builder()
                .projectAccessLevel(1)
                .groupAccessLevel(1)
                .build();
    }
}
