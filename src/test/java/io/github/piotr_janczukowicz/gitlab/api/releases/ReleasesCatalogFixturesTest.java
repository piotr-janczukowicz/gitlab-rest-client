package io.github.piotr_janczukowicz.gitlab.api.releases;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ReleasesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectReleasesCreateAssetsIsCopied() {
        final GitLabProjectReleasesCreateAssets fixture = ReleasesCatalogFixtures.projectReleasesCreateAssets();

        assertThat(GitLabProjectReleasesCreateAssetsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectReleasesCreateAssetsLinkIsCopied() {
        final GitLabProjectReleasesCreateAssetsLink fixture = ReleasesCatalogFixtures.projectReleasesCreateAssetsLink();

        assertThat(GitLabProjectReleasesCreateAssetsLinkBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectReleasesCreatePayloadIsCopied() {
        final GitLabProjectReleasesCreatePayload fixture = ReleasesCatalogFixtures.projectReleasesCreatePayload();

        assertThat(GitLabProjectReleasesCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectReleasesGetFilterIsCopied() {
        final GitLabProjectReleasesGetFilter fixture = ReleasesCatalogFixtures.projectReleasesGetFilter();

        assertThat(GitLabProjectReleasesGetFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectReleasesListFilterIsCopied() {
        final GitLabProjectReleasesListFilter fixture = ReleasesCatalogFixtures.projectReleasesListFilter();

        assertThat(GitLabProjectReleasesListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectReleasesUpdatePayloadIsCopied() {
        final GitLabProjectReleasesUpdatePayload fixture = ReleasesCatalogFixtures.projectReleasesUpdatePayload();

        assertThat(GitLabProjectReleasesUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
