package io.github.piotr_janczukowicz.gitlab.api.notes;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectNotesUpdateWikiPagesNotePayloadTest {

    @Test
    void constructor_shouldRefuse_whenBodyIsTooShort() {
        final GitLabProjectNotesUpdateWikiPagesNotePayloadBuilder builder =
                GitLabProjectNotesUpdateWikiPagesNotePayloadBuilder.builder(
                                NotesCatalogFixtures.projectNotesUpdateWikiPagesNotePayload())
                        .body("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenBodyHasTheMinimumLength() {
        final GitLabProjectNotesUpdateWikiPagesNotePayloadBuilder builder =
                GitLabProjectNotesUpdateWikiPagesNotePayloadBuilder.builder(
                                NotesCatalogFixtures.projectNotesUpdateWikiPagesNotePayload())
                        .body("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
