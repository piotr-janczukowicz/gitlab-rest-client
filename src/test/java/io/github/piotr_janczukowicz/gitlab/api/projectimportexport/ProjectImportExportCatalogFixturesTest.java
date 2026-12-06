package io.github.piotr_janczukowicz.gitlab.api.projectimportexport;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectImportExportCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectExportStatusIsCopied() {
        final GitLabProjectExportStatus fixture = ProjectImportExportCatalogFixtures.projectExportStatus();

        assertThat(GitLabProjectExportStatusBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectExportStatusLinksIsCopied() {
        final GitLabProjectExportStatusLinks fixture = ProjectImportExportCatalogFixtures.projectExportStatusLinks();

        assertThat(GitLabProjectExportStatusLinksBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectImportExportCreateProjectPayloadIsCopied() {
        final GitLabProjectImportExportCreateProjectPayload fixture =
                ProjectImportExportCatalogFixtures.projectImportExportCreateProjectPayload();

        assertThat(GitLabProjectImportExportCreateProjectPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectImportExportCreateProjectUploadIsCopied() {
        final GitLabProjectImportExportCreateProjectUpload fixture =
                ProjectImportExportCatalogFixtures.projectImportExportCreateProjectUpload();

        assertThat(GitLabProjectImportExportCreateProjectUploadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectImportExportGitPayloadIsCopied() {
        final GitLabProjectImportExportGitPayload fixture =
                ProjectImportExportCatalogFixtures.projectImportExportGitPayload();

        assertThat(GitLabProjectImportExportGitPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectImportExportRestoreGithubSyncPayloadIsCopied() {
        final GitLabProjectImportExportRestoreGithubSyncPayload fixture =
                ProjectImportExportCatalogFixtures.projectImportExportRestoreGithubSyncPayload();

        assertThat(GitLabProjectImportExportRestoreGithubSyncPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
