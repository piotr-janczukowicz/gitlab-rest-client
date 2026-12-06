package io.github.piotr_janczukowicz.gitlab.api.dependencymanagement;

public final class DependencyManagementCatalogFixtures {

    private DependencyManagementCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabDependencyManagementListFilter dependencyManagementListFilter() {
        return GitLabDependencyManagementListFilterBuilder.builder().id("id").build();
    }

    public static GitLabDependencyVulnerabilities dependencyVulnerabilities() {
        return GitLabDependencyVulnerabilitiesBuilder.builder()
                .occurrenceId(3_000_000_000L)
                .id(3_000_000_000L)
                .name("name")
                .url("url")
                .severity("severity")
                .build();
    }
}
