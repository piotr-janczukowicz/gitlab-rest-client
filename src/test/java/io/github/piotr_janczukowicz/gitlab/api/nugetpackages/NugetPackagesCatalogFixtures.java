package io.github.piotr_janczukowicz.gitlab.api.nugetpackages;

import java.util.List;

public final class NugetPackagesCatalogFixtures {

    private NugetPackagesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabNugetPackagesVersions nugetPackagesVersions() {
        return GitLabNugetPackagesVersionsBuilder.builder()
                .versions(List.of("1.3.0.17"))
                .build();
    }

    public static GitLabProjectNugetPackagesCallV2FindpackagesbyidFilter
            projectNugetPackagesCallV2FindpackagesbyidFilter() {
        return GitLabProjectNugetPackagesCallV2FindpackagesbyidFilterBuilder.builder()
                .id("id")
                .build();
    }

    public static GitLabProjectNugetPackagesCallV2PackagesFilter projectNugetPackagesCallV2PackagesFilter() {
        return GitLabProjectNugetPackagesCallV2PackagesFilterBuilder.builder()
                .filter("a1")
                .build();
    }

    public static GitLabProjectNugetPackagesGetQueryFilter projectNugetPackagesGetQueryFilter() {
        return GitLabProjectNugetPackagesGetQueryFilterBuilder.builder()
                .q("q")
                .skip(1)
                .take(1)
                .prerelease(true)
                .build();
    }
}
