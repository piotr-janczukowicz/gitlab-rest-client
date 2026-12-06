package io.github.piotr_janczukowicz.gitlab.api.codesuggestions;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CodeSuggestionsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCodeSuggestionsCreateCompletionContextIsCopied() {
        final GitLabCodeSuggestionsCreateCompletionContext fixture =
                CodeSuggestionsCatalogFixtures.codeSuggestionsCreateCompletionContext();

        assertThat(GitLabCodeSuggestionsCreateCompletionContextBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeSuggestionsCreateCompletionCurrentFileIsCopied() {
        final GitLabCodeSuggestionsCreateCompletionCurrentFile fixture =
                CodeSuggestionsCatalogFixtures.codeSuggestionsCreateCompletionCurrentFile();

        assertThat(GitLabCodeSuggestionsCreateCompletionCurrentFileBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeSuggestionsCreateCompletionPayloadIsCopied() {
        final GitLabCodeSuggestionsCreateCompletionPayload fixture =
                CodeSuggestionsCatalogFixtures.codeSuggestionsCreateCompletionPayload();

        assertThat(GitLabCodeSuggestionsCreateCompletionPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeSuggestionsDirectAccessPayloadIsCopied() {
        final GitLabCodeSuggestionsDirectAccessPayload fixture =
                CodeSuggestionsCatalogFixtures.codeSuggestionsDirectAccessPayload();

        assertThat(GitLabCodeSuggestionsDirectAccessPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeSuggestionsEnabledPayloadIsCopied() {
        final GitLabCodeSuggestionsEnabledPayload fixture =
                CodeSuggestionsCatalogFixtures.codeSuggestionsEnabledPayload();

        assertThat(GitLabCodeSuggestionsEnabledPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
