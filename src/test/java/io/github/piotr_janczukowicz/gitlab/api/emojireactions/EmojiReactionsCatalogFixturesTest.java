package io.github.piotr_janczukowicz.gitlab.api.emojireactions;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class EmojiReactionsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectEmojiReactionsCreateIssuesAwardEmojiPayloadIsCopied() {
        final GitLabProjectEmojiReactionsCreateIssuesAwardEmojiPayload fixture =
                EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateIssuesAwardEmojiPayload();

        assertThat(GitLabProjectEmojiReactionsCreateIssuesAwardEmojiPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectEmojiReactionsCreateIssuesNotesAwardEmojiPayloadIsCopied() {
        final GitLabProjectEmojiReactionsCreateIssuesNotesAwardEmojiPayload fixture =
                EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateIssuesNotesAwardEmojiPayload();

        assertThat(GitLabProjectEmojiReactionsCreateIssuesNotesAwardEmojiPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectEmojiReactionsCreateRequestsAwardEmojiPayloadIsCopied() {
        final GitLabProjectEmojiReactionsCreateRequestsAwardEmojiPayload fixture =
                EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateRequestsAwardEmojiPayload();

        assertThat(GitLabProjectEmojiReactionsCreateRequestsAwardEmojiPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectEmojiReactionsCreateRequestsNotesAwardEmojiPayloadIsCopied() {
        final GitLabProjectEmojiReactionsCreateRequestsNotesAwardEmojiPayload fixture =
                EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateRequestsNotesAwardEmojiPayload();

        assertThat(GitLabProjectEmojiReactionsCreateRequestsNotesAwardEmojiPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectEmojiReactionsCreateSnippetsAwardEmojiPayloadIsCopied() {
        final GitLabProjectEmojiReactionsCreateSnippetsAwardEmojiPayload fixture =
                EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateSnippetsAwardEmojiPayload();

        assertThat(GitLabProjectEmojiReactionsCreateSnippetsAwardEmojiPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectEmojiReactionsCreateSnippetsNotesAwardEmojiPayloadIsCopied() {
        final GitLabProjectEmojiReactionsCreateSnippetsNotesAwardEmojiPayload fixture =
                EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateSnippetsNotesAwardEmojiPayload();

        assertThat(GitLabProjectEmojiReactionsCreateSnippetsNotesAwardEmojiPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
