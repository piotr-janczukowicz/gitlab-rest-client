package io.github.piotr_janczukowicz.gitlab.api.nugetpackages;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class NugetPackagesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenNugetPackagesVersionsIsCopied() {
        final GitLabNugetPackagesVersions fixture = NugetPackagesCatalogFixtures.nugetPackagesVersions();

        assertThat(GitLabNugetPackagesVersionsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectNugetPackagesCallV2FindpackagesbyidFilterIsCopied() {
        final GitLabProjectNugetPackagesCallV2FindpackagesbyidFilter fixture =
                NugetPackagesCatalogFixtures.projectNugetPackagesCallV2FindpackagesbyidFilter();

        assertThat(GitLabProjectNugetPackagesCallV2FindpackagesbyidFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectNugetPackagesCallV2PackagesFilterIsCopied() {
        final GitLabProjectNugetPackagesCallV2PackagesFilter fixture =
                NugetPackagesCatalogFixtures.projectNugetPackagesCallV2PackagesFilter();

        assertThat(GitLabProjectNugetPackagesCallV2PackagesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectNugetPackagesGetQueryFilterIsCopied() {
        final GitLabProjectNugetPackagesGetQueryFilter fixture =
                NugetPackagesCatalogFixtures.projectNugetPackagesGetQueryFilter();

        assertThat(GitLabProjectNugetPackagesGetQueryFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
