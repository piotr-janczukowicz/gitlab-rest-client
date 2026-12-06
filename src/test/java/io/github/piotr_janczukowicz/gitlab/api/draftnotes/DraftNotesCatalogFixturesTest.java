package io.github.piotr_janczukowicz.gitlab.api.draftnotes;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DraftNotesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenDraftNoteIsCopied() {
        final GitLabDraftNote fixture = DraftNotesCatalogFixtures.draftNote();

        assertThat(GitLabDraftNoteBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDraftNotesBulkPublishPayloadIsCopied() {
        final GitLabProjectDraftNotesBulkPublishPayload fixture =
                DraftNotesCatalogFixtures.projectDraftNotesBulkPublishPayload();

        assertThat(GitLabProjectDraftNotesBulkPublishPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDraftNotesCreatePayloadIsCopied() {
        final GitLabProjectDraftNotesCreatePayload fixture = DraftNotesCatalogFixtures.projectDraftNotesCreatePayload();

        assertThat(GitLabProjectDraftNotesCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDraftNotesCreatePositionIsCopied() {
        final GitLabProjectDraftNotesCreatePosition fixture =
                DraftNotesCatalogFixtures.projectDraftNotesCreatePosition();

        assertThat(GitLabProjectDraftNotesCreatePositionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDraftNotesCreatePositionLineRangeIsCopied() {
        final GitLabProjectDraftNotesCreatePositionLineRange fixture =
                DraftNotesCatalogFixtures.projectDraftNotesCreatePositionLineRange();

        assertThat(GitLabProjectDraftNotesCreatePositionLineRangeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDraftNotesCreatePositionLineRangeEndIsCopied() {
        final GitLabProjectDraftNotesCreatePositionLineRangeEnd fixture =
                DraftNotesCatalogFixtures.projectDraftNotesCreatePositionLineRangeEnd();

        assertThat(GitLabProjectDraftNotesCreatePositionLineRangeEndBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDraftNotesCreatePositionLineRangeStartIsCopied() {
        final GitLabProjectDraftNotesCreatePositionLineRangeStart fixture =
                DraftNotesCatalogFixtures.projectDraftNotesCreatePositionLineRangeStart();

        assertThat(GitLabProjectDraftNotesCreatePositionLineRangeStartBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDraftNotesUpdatePayloadIsCopied() {
        final GitLabProjectDraftNotesUpdatePayload fixture = DraftNotesCatalogFixtures.projectDraftNotesUpdatePayload();

        assertThat(GitLabProjectDraftNotesUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDraftNotesUpdatePositionIsCopied() {
        final GitLabProjectDraftNotesUpdatePosition fixture =
                DraftNotesCatalogFixtures.projectDraftNotesUpdatePosition();

        assertThat(GitLabProjectDraftNotesUpdatePositionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDraftNotesUpdatePositionLineRangeIsCopied() {
        final GitLabProjectDraftNotesUpdatePositionLineRange fixture =
                DraftNotesCatalogFixtures.projectDraftNotesUpdatePositionLineRange();

        assertThat(GitLabProjectDraftNotesUpdatePositionLineRangeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDraftNotesUpdatePositionLineRangeEndIsCopied() {
        final GitLabProjectDraftNotesUpdatePositionLineRangeEnd fixture =
                DraftNotesCatalogFixtures.projectDraftNotesUpdatePositionLineRangeEnd();

        assertThat(GitLabProjectDraftNotesUpdatePositionLineRangeEndBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDraftNotesUpdatePositionLineRangeStartIsCopied() {
        final GitLabProjectDraftNotesUpdatePositionLineRangeStart fixture =
                DraftNotesCatalogFixtures.projectDraftNotesUpdatePositionLineRangeStart();

        assertThat(GitLabProjectDraftNotesUpdatePositionLineRangeStartBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
