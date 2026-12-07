package io.github.piotr_janczukowicz.gitlab.api.notes;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class NotesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGroupNotesCreateAwardEmojiPayloadIsCopied() {
        final GitLabGroupNotesCreateAwardEmojiPayload fixture =
                NotesCatalogFixtures.groupNotesCreateAwardEmojiPayload();

        assertThat(GitLabGroupNotesCreateAwardEmojiPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupNotesCreateDiscussionsNotesPayloadIsCopied() {
        final GitLabGroupNotesCreateDiscussionsNotesPayload fixture =
                NotesCatalogFixtures.groupNotesCreateDiscussionsNotesPayload();

        assertThat(GitLabGroupNotesCreateDiscussionsNotesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupNotesCreateEpicsNotesPayloadIsCopied() {
        final GitLabGroupNotesCreateEpicsNotesPayload fixture =
                NotesCatalogFixtures.groupNotesCreateEpicsNotesPayload();

        assertThat(GitLabGroupNotesCreateEpicsNotesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupNotesCreateWikiPagesNotePayloadIsCopied() {
        final GitLabGroupNotesCreateWikiPagesNotePayload fixture =
                NotesCatalogFixtures.groupNotesCreateWikiPagesNotePayload();

        assertThat(GitLabGroupNotesCreateWikiPagesNotePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupNotesListEpicsNotesFilterIsCopied() {
        final GitLabGroupNotesListEpicsNotesFilter fixture = NotesCatalogFixtures.groupNotesListEpicsNotesFilter();

        assertThat(GitLabGroupNotesListEpicsNotesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupNotesListWikiPagesNotesFilterIsCopied() {
        final GitLabGroupNotesListWikiPagesNotesFilter fixture =
                NotesCatalogFixtures.groupNotesListWikiPagesNotesFilter();

        assertThat(GitLabGroupNotesListWikiPagesNotesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupNotesUpdateDiscussionsNotesPayloadIsCopied() {
        final GitLabGroupNotesUpdateDiscussionsNotesPayload fixture =
                NotesCatalogFixtures.groupNotesUpdateDiscussionsNotesPayload();

        assertThat(GitLabGroupNotesUpdateDiscussionsNotesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupNotesUpdateEpicsNotesPayloadIsCopied() {
        final GitLabGroupNotesUpdateEpicsNotesPayload fixture =
                NotesCatalogFixtures.groupNotesUpdateEpicsNotesPayload();

        assertThat(GitLabGroupNotesUpdateEpicsNotesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupNotesUpdateWikiPagesNotePayloadIsCopied() {
        final GitLabGroupNotesUpdateWikiPagesNotePayload fixture =
                NotesCatalogFixtures.groupNotesUpdateWikiPagesNotePayload();

        assertThat(GitLabGroupNotesUpdateWikiPagesNotePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueNoteWithCommandSummaryIsCopied() {
        final GitLabIssueNoteWithCommandSummary fixture = NotesCatalogFixtures.issueNoteWithCommandSummary();

        assertThat(GitLabIssueNoteWithCommandSummaryBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectNotesCreateIssuesDiscussionsNotesPayloadIsCopied() {
        final GitLabProjectNotesCreateIssuesDiscussionsNotesPayload fixture =
                NotesCatalogFixtures.projectNotesCreateIssuesDiscussionsNotesPayload();

        assertThat(GitLabProjectNotesCreateIssuesDiscussionsNotesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectNotesCreateIssuesNotesPayloadIsCopied() {
        final GitLabProjectNotesCreateIssuesNotesPayload fixture =
                NotesCatalogFixtures.projectNotesCreateIssuesNotesPayload();

        assertThat(GitLabProjectNotesCreateIssuesNotesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectNotesCreateRequestsDiscussionsNotesPayloadIsCopied() {
        final GitLabProjectNotesCreateRequestsDiscussionsNotesPayload fixture =
                NotesCatalogFixtures.projectNotesCreateRequestsDiscussionsNotesPayload();

        assertThat(GitLabProjectNotesCreateRequestsDiscussionsNotesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectNotesCreateRequestsNotesPayloadIsCopied() {
        final GitLabProjectNotesCreateRequestsNotesPayload fixture =
                NotesCatalogFixtures.projectNotesCreateRequestsNotesPayload();

        assertThat(GitLabProjectNotesCreateRequestsNotesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectNotesCreateSnippetsDiscussionsNotesPayloadIsCopied() {
        final GitLabProjectNotesCreateSnippetsDiscussionsNotesPayload fixture =
                NotesCatalogFixtures.projectNotesCreateSnippetsDiscussionsNotesPayload();

        assertThat(GitLabProjectNotesCreateSnippetsDiscussionsNotesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectNotesCreateSnippetsNotesPayloadIsCopied() {
        final GitLabProjectNotesCreateSnippetsNotesPayload fixture =
                NotesCatalogFixtures.projectNotesCreateSnippetsNotesPayload();

        assertThat(GitLabProjectNotesCreateSnippetsNotesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectNotesCreateWikiPagesNotePayloadIsCopied() {
        final GitLabProjectNotesCreateWikiPagesNotePayload fixture =
                NotesCatalogFixtures.projectNotesCreateWikiPagesNotePayload();

        assertThat(GitLabProjectNotesCreateWikiPagesNotePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectNotesListIssuesNotesFilterIsCopied() {
        final GitLabProjectNotesListIssuesNotesFilter fixture =
                NotesCatalogFixtures.projectNotesListIssuesNotesFilter();

        assertThat(GitLabProjectNotesListIssuesNotesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectNotesListRequestsNotesFilterIsCopied() {
        final GitLabProjectNotesListRequestsNotesFilter fixture =
                NotesCatalogFixtures.projectNotesListRequestsNotesFilter();

        assertThat(GitLabProjectNotesListRequestsNotesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectNotesListSnippetsNotesFilterIsCopied() {
        final GitLabProjectNotesListSnippetsNotesFilter fixture =
                NotesCatalogFixtures.projectNotesListSnippetsNotesFilter();

        assertThat(GitLabProjectNotesListSnippetsNotesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectNotesListWikiPagesNotesFilterIsCopied() {
        final GitLabProjectNotesListWikiPagesNotesFilter fixture =
                NotesCatalogFixtures.projectNotesListWikiPagesNotesFilter();

        assertThat(GitLabProjectNotesListWikiPagesNotesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectNotesUpdateIssuesDiscussionsNotesPayloadIsCopied() {
        final GitLabProjectNotesUpdateIssuesDiscussionsNotesPayload fixture =
                NotesCatalogFixtures.projectNotesUpdateIssuesDiscussionsNotesPayload();

        assertThat(GitLabProjectNotesUpdateIssuesDiscussionsNotesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectNotesUpdateIssuesNotesPayloadIsCopied() {
        final GitLabProjectNotesUpdateIssuesNotesPayload fixture =
                NotesCatalogFixtures.projectNotesUpdateIssuesNotesPayload();

        assertThat(GitLabProjectNotesUpdateIssuesNotesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectNotesUpdateRequestsDiscussionsNotesPayloadIsCopied() {
        final GitLabProjectNotesUpdateRequestsDiscussionsNotesPayload fixture =
                NotesCatalogFixtures.projectNotesUpdateRequestsDiscussionsNotesPayload();

        assertThat(GitLabProjectNotesUpdateRequestsDiscussionsNotesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectNotesUpdateRequestsNotesPayloadIsCopied() {
        final GitLabProjectNotesUpdateRequestsNotesPayload fixture =
                NotesCatalogFixtures.projectNotesUpdateRequestsNotesPayload();

        assertThat(GitLabProjectNotesUpdateRequestsNotesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectNotesUpdateSnippetsDiscussionsNotesPayloadIsCopied() {
        final GitLabProjectNotesUpdateSnippetsDiscussionsNotesPayload fixture =
                NotesCatalogFixtures.projectNotesUpdateSnippetsDiscussionsNotesPayload();

        assertThat(GitLabProjectNotesUpdateSnippetsDiscussionsNotesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectNotesUpdateSnippetsNotesPayloadIsCopied() {
        final GitLabProjectNotesUpdateSnippetsNotesPayload fixture =
                NotesCatalogFixtures.projectNotesUpdateSnippetsNotesPayload();

        assertThat(GitLabProjectNotesUpdateSnippetsNotesPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectNotesUpdateWikiPagesNotePayloadIsCopied() {
        final GitLabProjectNotesUpdateWikiPagesNotePayload fixture =
                NotesCatalogFixtures.projectNotesUpdateWikiPagesNotePayload();

        assertThat(GitLabProjectNotesUpdateWikiPagesNotePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
