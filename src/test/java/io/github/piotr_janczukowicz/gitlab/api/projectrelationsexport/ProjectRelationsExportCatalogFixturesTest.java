package io.github.piotr_janczukowicz.gitlab.api.projectrelationsexport;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectRelationsExportCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectRelationsExportCreatePayloadIsCopied() {
        final GitLabProjectRelationsExportCreatePayload fixture =
                ProjectRelationsExportCatalogFixtures.projectRelationsExportCreatePayload();

        assertThat(GitLabProjectRelationsExportCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectRelationsExportGetDownloadFilterIsCopied() {
        final GitLabProjectRelationsExportGetDownloadFilter fixture =
                ProjectRelationsExportCatalogFixtures.projectRelationsExportGetDownloadFilter();

        assertThat(GitLabProjectRelationsExportGetDownloadFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectRelationsExportGetStatusFilterIsCopied() {
        final GitLabProjectRelationsExportGetStatusFilter fixture =
                ProjectRelationsExportCatalogFixtures.projectRelationsExportGetStatusFilter();

        assertThat(GitLabProjectRelationsExportGetStatusFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
