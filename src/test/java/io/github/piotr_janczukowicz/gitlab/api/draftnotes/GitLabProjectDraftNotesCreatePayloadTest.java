package io.github.piotr_janczukowicz.gitlab.api.draftnotes;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectDraftNotesCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNoteIsNull() {
        final GitLabProjectDraftNotesCreatePayloadBuilder builder = GitLabProjectDraftNotesCreatePayloadBuilder.builder(
                        DraftNotesCatalogFixtures.projectDraftNotesCreatePayload())
                .note(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("note");
    }
}
