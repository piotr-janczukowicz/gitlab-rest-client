package io.github.piotr_janczukowicz.gitlab.api.dependencies;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DependenciesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenDependencyIsCopied() {
        final GitLabDependency fixture = DependenciesCatalogFixtures.dependency();

        assertThat(GitLabDependencyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependencyEntityLicenseEntityIsCopied() {
        final GitLabDependencyEntityLicenseEntity fixture = DependenciesCatalogFixtures.dependencyEntityLicenseEntity();

        assertThat(GitLabDependencyEntityLicenseEntityBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependencyEntityVulnerabilityEntityIsCopied() {
        final GitLabDependencyEntityVulnerabilityEntity fixture =
                DependenciesCatalogFixtures.dependencyEntityVulnerabilityEntity();

        assertThat(GitLabDependencyEntityVulnerabilityEntityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDependenciesListFilterIsCopied() {
        final GitLabProjectDependenciesListFilter fixture = DependenciesCatalogFixtures.projectDependenciesListFilter();

        assertThat(GitLabProjectDependenciesListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
