package io.github.piotr_janczukowicz.gitlab.api.dependencies;

import java.util.List;

public final class DependenciesCatalogFixtures {

    private DependenciesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabDependency dependency() {
        return GitLabDependencyBuilder.builder()
                .name("name")
                .version("version")
                .packageManager("package_manager")
                .dependencyFilePath("dependency_file_path")
                .vulnerabilities(List.of(dependencyEntityVulnerabilityEntity()))
                .licenses(List.of(dependencyEntityLicenseEntity()))
                .malware(true)
                .build();
    }

    public static GitLabDependencyEntityLicenseEntity dependencyEntityLicenseEntity() {
        return GitLabDependencyEntityLicenseEntityBuilder.builder()
                .spdxIdentifier("spdx_identifier")
                .name("name")
                .url("url")
                .build();
    }

    public static GitLabDependencyEntityVulnerabilityEntity dependencyEntityVulnerabilityEntity() {
        return GitLabDependencyEntityVulnerabilityEntityBuilder.builder()
                .severity("severity")
                .id(3_000_000_000L)
                .name("name")
                .url("url")
                .build();
    }

    public static GitLabProjectDependenciesListFilter projectDependenciesListFilter() {
        return GitLabProjectDependenciesListFilterBuilder.builder()
                .packageManager(List.of(GitLabProjectDependenciesListPackageManager.BUNDLER))
                .build();
    }
}
