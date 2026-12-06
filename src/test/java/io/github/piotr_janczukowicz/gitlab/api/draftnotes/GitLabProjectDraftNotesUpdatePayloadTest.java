package io.github.piotr_janczukowicz.gitlab.api.draftnotes;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectDraftNotesUpdatePayloadTest {

    @Test
    void constructor_shouldRefuse_whenNoteIsTooShort() {
        final GitLabProjectDraftNotesUpdatePayloadBuilder builder = GitLabProjectDraftNotesUpdatePayloadBuilder.builder(
                        DraftNotesCatalogFixtures.projectDraftNotesUpdatePayload())
                .note("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNoteHasTheMinimumLength() {
        final GitLabProjectDraftNotesUpdatePayloadBuilder builder = GitLabProjectDraftNotesUpdatePayloadBuilder.builder(
                        DraftNotesCatalogFixtures.projectDraftNotesUpdatePayload())
                .note("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
