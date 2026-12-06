package io.github.piotr_janczukowicz.gitlab.api.conanv2distributions;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ConanV2DistributionsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenPackageConanFilesListIsCopied() {
        final GitLabPackageConanFilesList fixture = ConanV2DistributionsCatalogFixtures.packageConanFilesList();

        assertThat(GitLabPackageConanFilesListBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPackageConanPackageRevisionsIsCopied() {
        final GitLabPackageConanPackageRevisions fixture =
                ConanV2DistributionsCatalogFixtures.packageConanPackageRevisions();

        assertThat(GitLabPackageConanPackageRevisionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPackageConanRecipeRevisionsIsCopied() {
        final GitLabPackageConanRecipeRevisions fixture =
                ConanV2DistributionsCatalogFixtures.packageConanRecipeRevisions();

        assertThat(GitLabPackageConanRecipeRevisionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPackageConanRevisionIsCopied() {
        final GitLabPackageConanRevision fixture = ConanV2DistributionsCatalogFixtures.packageConanRevision();

        assertThat(GitLabPackageConanRevisionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectConanV2DistributionsCallV2ConansSearchFilterIsCopied() {
        final GitLabProjectConanV2DistributionsCallV2ConansSearchFilter fixture =
                ConanV2DistributionsCatalogFixtures.projectConanV2DistributionsCallV2ConansSearchFilter();

        assertThat(GitLabProjectConanV2DistributionsCallV2ConansSearchFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
