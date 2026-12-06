package io.github.piotr_janczukowicz.gitlab.api.npmrepository;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class NpmRepositoryCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenNpmPackageIsCopied() {
        final GitLabNpmPackage fixture = NpmRepositoryCatalogFixtures.npmPackage();

        assertThat(GitLabNpmPackageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenNpmPackageTagIsCopied() {
        final GitLabNpmPackageTag fixture = NpmRepositoryCatalogFixtures.npmPackageTag();

        assertThat(GitLabNpmPackageTagBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
