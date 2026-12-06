package io.github.piotr_janczukowicz.gitlab.api.groupimportandexport;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GroupImportAndExportCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGroupImportAndExportCreateExportRelationPayloadIsCopied() {
        final GitLabGroupImportAndExportCreateExportRelationPayload fixture =
                GroupImportAndExportCatalogFixtures.groupImportAndExportCreateExportRelationPayload();

        assertThat(GitLabGroupImportAndExportCreateExportRelationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupImportAndExportGetExportRelationsDownloadFilterIsCopied() {
        final GitLabGroupImportAndExportGetExportRelationsDownloadFilter fixture =
                GroupImportAndExportCatalogFixtures.groupImportAndExportGetExportRelationsDownloadFilter();

        assertThat(GitLabGroupImportAndExportGetExportRelationsDownloadFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupImportAndExportGetExportRelationsStatusFilterIsCopied() {
        final GitLabGroupImportAndExportGetExportRelationsStatusFilter fixture =
                GroupImportAndExportCatalogFixtures.groupImportAndExportGetExportRelationsStatusFilter();

        assertThat(GitLabGroupImportAndExportGetExportRelationsStatusFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
