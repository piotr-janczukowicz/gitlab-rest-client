package io.github.piotr_janczukowicz.gitlab.api.conanv1distributions;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ConanV1DistributionsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenPackageConanPackageManifestIsCopied() {
        final GitLabPackageConanPackageManifest fixture =
                ConanV1DistributionsCatalogFixtures.packageConanPackageManifest();

        assertThat(GitLabPackageConanPackageManifestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPackageConanPackageSnapshotIsCopied() {
        final GitLabPackageConanPackageSnapshot fixture =
                ConanV1DistributionsCatalogFixtures.packageConanPackageSnapshot();

        assertThat(GitLabPackageConanPackageSnapshotBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPackageConanRecipeManifestIsCopied() {
        final GitLabPackageConanRecipeManifest fixture =
                ConanV1DistributionsCatalogFixtures.packageConanRecipeManifest();

        assertThat(GitLabPackageConanRecipeManifestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPackageConanRecipeSnapshotIsCopied() {
        final GitLabPackageConanRecipeSnapshot fixture =
                ConanV1DistributionsCatalogFixtures.packageConanRecipeSnapshot();

        assertThat(GitLabPackageConanRecipeSnapshotBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPackageConanUploadUrlsIsCopied() {
        final GitLabPackageConanUploadUrls fixture = ConanV1DistributionsCatalogFixtures.packageConanUploadUrls();

        assertThat(GitLabPackageConanUploadUrlsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectConanV1DistributionsCallProjectV1ConansSearchFilterIsCopied() {
        final GitLabProjectConanV1DistributionsCallProjectV1ConansSearchFilter fixture =
                ConanV1DistributionsCatalogFixtures.projectConanV1DistributionsCallProjectV1ConansSearchFilter();

        assertThat(GitLabProjectConanV1DistributionsCallProjectV1ConansSearchFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectConanV1DistributionsCallV1ConansSearchFilterIsCopied() {
        final GitLabProjectConanV1DistributionsCallV1ConansSearchFilter fixture =
                ConanV1DistributionsCatalogFixtures.projectConanV1DistributionsCallV1ConansSearchFilter();

        assertThat(GitLabProjectConanV1DistributionsCallV1ConansSearchFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
