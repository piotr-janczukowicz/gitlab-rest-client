package io.github.piotr_janczukowicz.gitlab.api.codesuggestions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCodeSuggestionsCreateCompletionPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenCurrentFileIsNull() {
        final GitLabCodeSuggestionsCreateCompletionPayloadBuilder builder =
                GitLabCodeSuggestionsCreateCompletionPayloadBuilder.builder(
                                CodeSuggestionsCatalogFixtures.codeSuggestionsCreateCompletionPayload())
                        .currentFile(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("currentFile");
    }

    @Test
    void constructor_shouldRefuse_whenUserInstructionIsTooLong() {
        final GitLabCodeSuggestionsCreateCompletionPayloadBuilder builder =
                GitLabCodeSuggestionsCreateCompletionPayloadBuilder.builder(
                                CodeSuggestionsCatalogFixtures.codeSuggestionsCreateCompletionPayload())
                        .userInstruction("x".repeat(600_001));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenUserInstructionHasTheMaximumLength() {
        final GitLabCodeSuggestionsCreateCompletionPayloadBuilder builder =
                GitLabCodeSuggestionsCreateCompletionPayloadBuilder.builder(
                                CodeSuggestionsCatalogFixtures.codeSuggestionsCreateCompletionPayload())
                        .userInstruction("x".repeat(600_000));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldCopyContext_whenSourceChanges() {
        final List<GitLabCodeSuggestionsCreateCompletionContext> source =
                new ArrayList<>(List.of(CodeSuggestionsCatalogFixtures.codeSuggestionsCreateCompletionContext()));
        final GitLabCodeSuggestionsCreateCompletionPayload value =
                GitLabCodeSuggestionsCreateCompletionPayloadBuilder.builder(
                                CodeSuggestionsCatalogFixtures.codeSuggestionsCreateCompletionPayload())
                        .context(source)
                        .build();

        source.clear();

        assertThat(value.context())
                .isEqualTo(List.of(CodeSuggestionsCatalogFixtures.codeSuggestionsCreateCompletionContext()));
    }
}
