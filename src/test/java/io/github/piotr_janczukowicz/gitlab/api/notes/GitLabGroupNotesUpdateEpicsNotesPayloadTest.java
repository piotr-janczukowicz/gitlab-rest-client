package io.github.piotr_janczukowicz.gitlab.api.notes;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupNotesUpdateEpicsNotesPayloadTest {

    @Test
    void constructor_shouldRefuse_whenBodyIsTooShort() {
        final GitLabGroupNotesUpdateEpicsNotesPayloadBuilder builder =
                GitLabGroupNotesUpdateEpicsNotesPayloadBuilder.builder(
                                NotesCatalogFixtures.groupNotesUpdateEpicsNotesPayload())
                        .body("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenBodyHasTheMinimumLength() {
        final GitLabGroupNotesUpdateEpicsNotesPayloadBuilder builder =
                GitLabGroupNotesUpdateEpicsNotesPayloadBuilder.builder(
                                NotesCatalogFixtures.groupNotesUpdateEpicsNotesPayload())
                        .body("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
