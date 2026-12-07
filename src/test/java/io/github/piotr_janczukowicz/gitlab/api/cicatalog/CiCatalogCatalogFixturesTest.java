package io.github.piotr_janczukowicz.gitlab.api.cicatalog;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CiCatalogCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCiCatalogBundledComponentIsCopied() {
        final GitLabCiCatalogBundledComponent fixture = CiCatalogCatalogFixtures.ciCatalogBundledComponent();

        assertThat(GitLabCiCatalogBundledComponentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiCatalogBundledComponentContentIsCopied() {
        final GitLabCiCatalogBundledComponentContent fixture =
                CiCatalogCatalogFixtures.ciCatalogBundledComponentContent();

        assertThat(GitLabCiCatalogBundledComponentContentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiCatalogBundledVersionIsCopied() {
        final GitLabCiCatalogBundledVersion fixture = CiCatalogCatalogFixtures.ciCatalogBundledVersion();

        assertThat(GitLabCiCatalogBundledVersionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiCatalogGetBundledComponentsComponentFilterIsCopied() {
        final GitLabCiCatalogGetBundledComponentsComponentFilter fixture =
                CiCatalogCatalogFixtures.ciCatalogGetBundledComponentsComponentFilter();

        assertThat(GitLabCiCatalogGetBundledComponentsComponentFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiCatalogGetBundledComponentsVersionFilterIsCopied() {
        final GitLabCiCatalogGetBundledComponentsVersionFilter fixture =
                CiCatalogCatalogFixtures.ciCatalogGetBundledComponentsVersionFilter();

        assertThat(GitLabCiCatalogGetBundledComponentsVersionFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiCatalogListBundledComponentsFilterIsCopied() {
        final GitLabCiCatalogListBundledComponentsFilter fixture =
                CiCatalogCatalogFixtures.ciCatalogListBundledComponentsFilter();

        assertThat(GitLabCiCatalogListBundledComponentsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
