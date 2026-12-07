package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class OfflineTransfersCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenImportOfflineExportIsCopied() {
        final GitLabImportOfflineExport fixture = OfflineTransfersCatalogFixtures.importOfflineExport();

        assertThat(GitLabImportOfflineExportBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenImportOfflineImportIsCopied() {
        final GitLabImportOfflineImport fixture = OfflineTransfersCatalogFixtures.importOfflineImport();

        assertThat(GitLabImportOfflineImportBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOfflineTransfersCreateExportsAwsS3ConfigurationIsCopied() {
        final GitLabOfflineTransfersCreateExportsAwsS3Configuration fixture =
                OfflineTransfersCatalogFixtures.offlineTransfersCreateExportsAwsS3Configuration();

        assertThat(GitLabOfflineTransfersCreateExportsAwsS3ConfigurationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOfflineTransfersCreateExportsEntityIsCopied() {
        final GitLabOfflineTransfersCreateExportsEntity fixture =
                OfflineTransfersCatalogFixtures.offlineTransfersCreateExportsEntity();

        assertThat(GitLabOfflineTransfersCreateExportsEntityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOfflineTransfersCreateExportsGcsAdcConfigurationIsCopied() {
        final GitLabOfflineTransfersCreateExportsGcsAdcConfiguration fixture =
                OfflineTransfersCatalogFixtures.offlineTransfersCreateExportsGcsAdcConfiguration();

        assertThat(GitLabOfflineTransfersCreateExportsGcsAdcConfigurationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOfflineTransfersCreateExportsGcsConfigurationIsCopied() {
        final GitLabOfflineTransfersCreateExportsGcsConfiguration fixture =
                OfflineTransfersCatalogFixtures.offlineTransfersCreateExportsGcsConfiguration();

        assertThat(GitLabOfflineTransfersCreateExportsGcsConfigurationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOfflineTransfersCreateExportsGcsHmacConfigurationIsCopied() {
        final GitLabOfflineTransfersCreateExportsGcsHmacConfiguration fixture =
                OfflineTransfersCatalogFixtures.offlineTransfersCreateExportsGcsHmacConfiguration();

        assertThat(GitLabOfflineTransfersCreateExportsGcsHmacConfigurationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOfflineTransfersCreateExportsPayloadIsCopied() {
        final GitLabOfflineTransfersCreateExportsPayload fixture =
                OfflineTransfersCatalogFixtures.offlineTransfersCreateExportsPayload();

        assertThat(GitLabOfflineTransfersCreateExportsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOfflineTransfersCreateExportsS3CompatibleConfigurationIsCopied() {
        final GitLabOfflineTransfersCreateExportsS3CompatibleConfiguration fixture =
                OfflineTransfersCatalogFixtures.offlineTransfersCreateExportsS3CompatibleConfiguration();

        assertThat(GitLabOfflineTransfersCreateExportsS3CompatibleConfigurationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOfflineTransfersCreateImportAllIsCopied() {
        final GitLabOfflineTransfersCreateImportAll fixture =
                OfflineTransfersCatalogFixtures.offlineTransfersCreateImportAll();

        assertThat(GitLabOfflineTransfersCreateImportAllBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOfflineTransfersCreateImportsAwsS3ConfigurationIsCopied() {
        final GitLabOfflineTransfersCreateImportsAwsS3Configuration fixture =
                OfflineTransfersCatalogFixtures.offlineTransfersCreateImportsAwsS3Configuration();

        assertThat(GitLabOfflineTransfersCreateImportsAwsS3ConfigurationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOfflineTransfersCreateImportsEntityIsCopied() {
        final GitLabOfflineTransfersCreateImportsEntity fixture =
                OfflineTransfersCatalogFixtures.offlineTransfersCreateImportsEntity();

        assertThat(GitLabOfflineTransfersCreateImportsEntityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOfflineTransfersCreateImportsGcsAdcConfigurationIsCopied() {
        final GitLabOfflineTransfersCreateImportsGcsAdcConfiguration fixture =
                OfflineTransfersCatalogFixtures.offlineTransfersCreateImportsGcsAdcConfiguration();

        assertThat(GitLabOfflineTransfersCreateImportsGcsAdcConfigurationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOfflineTransfersCreateImportsGcsConfigurationIsCopied() {
        final GitLabOfflineTransfersCreateImportsGcsConfiguration fixture =
                OfflineTransfersCatalogFixtures.offlineTransfersCreateImportsGcsConfiguration();

        assertThat(GitLabOfflineTransfersCreateImportsGcsConfigurationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOfflineTransfersCreateImportsGcsHmacConfigurationIsCopied() {
        final GitLabOfflineTransfersCreateImportsGcsHmacConfiguration fixture =
                OfflineTransfersCatalogFixtures.offlineTransfersCreateImportsGcsHmacConfiguration();

        assertThat(GitLabOfflineTransfersCreateImportsGcsHmacConfigurationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOfflineTransfersCreateImportsPayloadIsCopied() {
        final GitLabOfflineTransfersCreateImportsPayload fixture =
                OfflineTransfersCatalogFixtures.offlineTransfersCreateImportsPayload();

        assertThat(GitLabOfflineTransfersCreateImportsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOfflineTransfersCreateImportsS3CompatibleConfigurationIsCopied() {
        final GitLabOfflineTransfersCreateImportsS3CompatibleConfiguration fixture =
                OfflineTransfersCatalogFixtures.offlineTransfersCreateImportsS3CompatibleConfiguration();

        assertThat(GitLabOfflineTransfersCreateImportsS3CompatibleConfigurationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOfflineTransfersListExportsFilterIsCopied() {
        final GitLabOfflineTransfersListExportsFilter fixture =
                OfflineTransfersCatalogFixtures.offlineTransfersListExportsFilter();

        assertThat(GitLabOfflineTransfersListExportsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOfflineTransfersListImportsFilterIsCopied() {
        final GitLabOfflineTransfersListImportsFilter fixture =
                OfflineTransfersCatalogFixtures.offlineTransfersListImportsFilter();

        assertThat(GitLabOfflineTransfersListImportsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
