package io.github.piotr_janczukowicz.gitlab.api.cicatalog;

import java.time.Instant;
import java.util.Map;

public final class CiCatalogCatalogFixtures {

    private CiCatalogCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabCiCatalogBundledComponent ciCatalogBundledComponent() {
        return GitLabCiCatalogBundledComponentBuilder.builder()
                .serverFqdn("gitlab.com")
                .fullPath("components/sast")
                .semver("1.2.0")
                .name("sast")
                .fileSha256("ed7002b439e9ac845f22357d822bac1444730fbdb6016d3ec9432297b9ec9f73")
                .build();
    }

    public static GitLabCiCatalogBundledComponentContent ciCatalogBundledComponentContent() {
        return GitLabCiCatalogBundledComponentContentBuilder.builder()
                .serverFqdn("gitlab.com")
                .fullPath("components/sast")
                .semver("1.2.0")
                .name("sast")
                .fileSha256("ed7002b439e9ac845f22357d822bac1444730fbdb6016d3ec9432297b9ec9f73")
                .spec(Map.of("key", "value"))
                .content("{\"format_version\":1}")
                .build();
    }

    public static GitLabCiCatalogBundledVersion ciCatalogBundledVersion() {
        return GitLabCiCatalogBundledVersionBuilder.builder()
                .serverFqdn("gitlab.com")
                .fullPath("components/sast")
                .name("SAST")
                .description("Static analysis")
                .semver("1.2.0")
                .releasedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .readme("# SAST")
                .build();
    }

    public static GitLabCiCatalogGetBundledComponentsComponentFilter ciCatalogGetBundledComponentsComponentFilter() {
        return GitLabCiCatalogGetBundledComponentsComponentFilterBuilder.builder()
                .serverFqdn("server_fqdn")
                .fullPath("full_path")
                .semver("semver")
                .name("name")
                .build();
    }

    public static GitLabCiCatalogGetBundledComponentsVersionFilter ciCatalogGetBundledComponentsVersionFilter() {
        return GitLabCiCatalogGetBundledComponentsVersionFilterBuilder.builder()
                .serverFqdn("server_fqdn")
                .fullPath("full_path")
                .semver("semver")
                .build();
    }

    public static GitLabCiCatalogListBundledComponentsFilter ciCatalogListBundledComponentsFilter() {
        return GitLabCiCatalogListBundledComponentsFilterBuilder.builder()
                .cursor("cursor")
                .orderBy(GitLabCiCatalogListBundledComponentsOrderBy.ID)
                .sort(GitLabCiCatalogListBundledComponentsSort.ASC)
                .build();
    }
}
