package io.github.piotr_janczukowicz.gitlab.api.codesuggestions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabCodeSuggestionsCreateCompletionContextTest {

    private static GitLabCodeSuggestionsCreateCompletionContextBuilder valid() {
        return GitLabCodeSuggestionsCreateCompletionContextBuilder.builder(
                CodeSuggestionsCatalogFixtures.codeSuggestionsCreateCompletionContext());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("type", valid().type(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("content", valid().content(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabCodeSuggestionsCreateCompletionContextBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenNameIsTooShort() {
        final GitLabCodeSuggestionsCreateCompletionContextBuilder builder =
                GitLabCodeSuggestionsCreateCompletionContextBuilder.builder(
                                CodeSuggestionsCatalogFixtures.codeSuggestionsCreateCompletionContext())
                        .name("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNameHasTheMinimumLength() {
        final GitLabCodeSuggestionsCreateCompletionContextBuilder builder =
                GitLabCodeSuggestionsCreateCompletionContextBuilder.builder(
                                CodeSuggestionsCatalogFixtures.codeSuggestionsCreateCompletionContext())
                        .name("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenNameIsTooLong() {
        final GitLabCodeSuggestionsCreateCompletionContextBuilder builder =
                GitLabCodeSuggestionsCreateCompletionContextBuilder.builder(
                                CodeSuggestionsCatalogFixtures.codeSuggestionsCreateCompletionContext())
                        .name("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNameHasTheMaximumLength() {
        final GitLabCodeSuggestionsCreateCompletionContextBuilder builder =
                GitLabCodeSuggestionsCreateCompletionContextBuilder.builder(
                                CodeSuggestionsCatalogFixtures.codeSuggestionsCreateCompletionContext())
                        .name("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenContentIsTooShort() {
        final GitLabCodeSuggestionsCreateCompletionContextBuilder builder =
                GitLabCodeSuggestionsCreateCompletionContextBuilder.builder(
                                CodeSuggestionsCatalogFixtures.codeSuggestionsCreateCompletionContext())
                        .content("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenContentHasTheMinimumLength() {
        final GitLabCodeSuggestionsCreateCompletionContextBuilder builder =
                GitLabCodeSuggestionsCreateCompletionContextBuilder.builder(
                                CodeSuggestionsCatalogFixtures.codeSuggestionsCreateCompletionContext())
                        .content("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenContentIsTooLong() {
        final GitLabCodeSuggestionsCreateCompletionContextBuilder builder =
                GitLabCodeSuggestionsCreateCompletionContextBuilder.builder(
                                CodeSuggestionsCatalogFixtures.codeSuggestionsCreateCompletionContext())
                        .content("x".repeat(600_001));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenContentHasTheMaximumLength() {
        final GitLabCodeSuggestionsCreateCompletionContextBuilder builder =
                GitLabCodeSuggestionsCreateCompletionContextBuilder.builder(
                                CodeSuggestionsCatalogFixtures.codeSuggestionsCreateCompletionContext())
                        .content("x".repeat(600_000));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
