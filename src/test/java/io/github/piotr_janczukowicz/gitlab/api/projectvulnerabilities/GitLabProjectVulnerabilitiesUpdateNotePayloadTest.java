package io.github.piotr_janczukowicz.gitlab.api.projectvulnerabilities;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectVulnerabilitiesUpdateNotePayloadTest {

    @Test
    void constructor_shouldRefuse_whenBodyIsTooShort() {
        final GitLabProjectVulnerabilitiesUpdateNotePayloadBuilder builder =
                GitLabProjectVulnerabilitiesUpdateNotePayloadBuilder.builder(
                                ProjectVulnerabilitiesCatalogFixtures.projectVulnerabilitiesUpdateNotePayload())
                        .body("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenBodyHasTheMinimumLength() {
        final GitLabProjectVulnerabilitiesUpdateNotePayloadBuilder builder =
                GitLabProjectVulnerabilitiesUpdateNotePayloadBuilder.builder(
                                ProjectVulnerabilitiesCatalogFixtures.projectVulnerabilitiesUpdateNotePayload())
                        .body("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
