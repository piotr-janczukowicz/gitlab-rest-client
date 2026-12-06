package io.github.piotr_janczukowicz.gitlab.api.codesuggestions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCodeSuggestionsCreateCompletionCurrentFileTest {

    @Test
    void constructor_shouldRefuseNull_whenFileNameIsNull() {
        final GitLabCodeSuggestionsCreateCompletionCurrentFileBuilder builder =
                GitLabCodeSuggestionsCreateCompletionCurrentFileBuilder.builder(
                                CodeSuggestionsCatalogFixtures.codeSuggestionsCreateCompletionCurrentFile())
                        .fileName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fileName");
    }

    @Test
    void constructor_shouldRefuse_whenFileNameIsTooLong() {
        final GitLabCodeSuggestionsCreateCompletionCurrentFileBuilder builder =
                GitLabCodeSuggestionsCreateCompletionCurrentFileBuilder.builder(
                                CodeSuggestionsCatalogFixtures.codeSuggestionsCreateCompletionCurrentFile())
                        .fileName("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenFileNameHasTheMaximumLength() {
        final GitLabCodeSuggestionsCreateCompletionCurrentFileBuilder builder =
                GitLabCodeSuggestionsCreateCompletionCurrentFileBuilder.builder(
                                CodeSuggestionsCatalogFixtures.codeSuggestionsCreateCompletionCurrentFile())
                        .fileName("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuseNull_whenContentAboveCursorIsNull() {
        final GitLabCodeSuggestionsCreateCompletionCurrentFileBuilder builder =
                GitLabCodeSuggestionsCreateCompletionCurrentFileBuilder.builder(
                                CodeSuggestionsCatalogFixtures.codeSuggestionsCreateCompletionCurrentFile())
                        .contentAboveCursor(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("contentAboveCursor");
    }

    @Test
    void constructor_shouldRefuse_whenContentAboveCursorIsTooLong() {
        final GitLabCodeSuggestionsCreateCompletionCurrentFileBuilder builder =
                GitLabCodeSuggestionsCreateCompletionCurrentFileBuilder.builder(
                                CodeSuggestionsCatalogFixtures.codeSuggestionsCreateCompletionCurrentFile())
                        .contentAboveCursor("x".repeat(400_001));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenContentAboveCursorHasTheMaximumLength() {
        final GitLabCodeSuggestionsCreateCompletionCurrentFileBuilder builder =
                GitLabCodeSuggestionsCreateCompletionCurrentFileBuilder.builder(
                                CodeSuggestionsCatalogFixtures.codeSuggestionsCreateCompletionCurrentFile())
                        .contentAboveCursor("x".repeat(400_000));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenContentBelowCursorIsTooLong() {
        final GitLabCodeSuggestionsCreateCompletionCurrentFileBuilder builder =
                GitLabCodeSuggestionsCreateCompletionCurrentFileBuilder.builder(
                                CodeSuggestionsCatalogFixtures.codeSuggestionsCreateCompletionCurrentFile())
                        .contentBelowCursor("x".repeat(400_001));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenContentBelowCursorHasTheMaximumLength() {
        final GitLabCodeSuggestionsCreateCompletionCurrentFileBuilder builder =
                GitLabCodeSuggestionsCreateCompletionCurrentFileBuilder.builder(
                                CodeSuggestionsCatalogFixtures.codeSuggestionsCreateCompletionCurrentFile())
                        .contentBelowCursor("x".repeat(400_000));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
