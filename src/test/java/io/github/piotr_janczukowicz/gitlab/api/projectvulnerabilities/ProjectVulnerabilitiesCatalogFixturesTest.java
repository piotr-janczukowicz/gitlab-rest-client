package io.github.piotr_janczukowicz.gitlab.api.projectvulnerabilities;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectVulnerabilitiesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectVulnerabilitiesCreateNotePayloadIsCopied() {
        final GitLabProjectVulnerabilitiesCreateNotePayload fixture =
                ProjectVulnerabilitiesCatalogFixtures.projectVulnerabilitiesCreateNotePayload();

        assertThat(GitLabProjectVulnerabilitiesCreateNotePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectVulnerabilitiesCreatePayloadIsCopied() {
        final GitLabProjectVulnerabilitiesCreatePayload fixture =
                ProjectVulnerabilitiesCatalogFixtures.projectVulnerabilitiesCreatePayload();

        assertThat(GitLabProjectVulnerabilitiesCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectVulnerabilitiesListNotesFilterIsCopied() {
        final GitLabProjectVulnerabilitiesListNotesFilter fixture =
                ProjectVulnerabilitiesCatalogFixtures.projectVulnerabilitiesListNotesFilter();

        assertThat(GitLabProjectVulnerabilitiesListNotesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectVulnerabilitiesUpdateNotePayloadIsCopied() {
        final GitLabProjectVulnerabilitiesUpdateNotePayload fixture =
                ProjectVulnerabilitiesCatalogFixtures.projectVulnerabilitiesUpdateNotePayload();

        assertThat(GitLabProjectVulnerabilitiesUpdateNotePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
