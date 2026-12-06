package io.github.piotr_janczukowicz.gitlab.api.dependencymanagement;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DependencyManagementCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenDependencyManagementListFilterIsCopied() {
        final GitLabDependencyManagementListFilter fixture =
                DependencyManagementCatalogFixtures.dependencyManagementListFilter();

        assertThat(GitLabDependencyManagementListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDependencyVulnerabilitiesIsCopied() {
        final GitLabDependencyVulnerabilities fixture = DependencyManagementCatalogFixtures.dependencyVulnerabilities();

        assertThat(GitLabDependencyVulnerabilitiesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
