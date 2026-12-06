package io.github.piotr_janczukowicz.gitlab.api.gitlabduochatcompletions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoChatCompletionsCreateCurrentFileTest {

    @Test
    void constructor_shouldRefuse_whenFileNameIsTooLong() {
        final GitLabDuoChatCompletionsCreateCurrentFileBuilder builder =
                GitLabDuoChatCompletionsCreateCurrentFileBuilder.builder(
                                DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreateCurrentFile())
                        .fileName("x".repeat(1001));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenFileNameHasTheMaximumLength() {
        final GitLabDuoChatCompletionsCreateCurrentFileBuilder builder =
                GitLabDuoChatCompletionsCreateCurrentFileBuilder.builder(
                                DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreateCurrentFile())
                        .fileName("x".repeat(1000));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenContentAboveCursorIsTooLong() {
        final GitLabDuoChatCompletionsCreateCurrentFileBuilder builder =
                GitLabDuoChatCompletionsCreateCurrentFileBuilder.builder(
                                DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreateCurrentFile())
                        .contentAboveCursor("x".repeat(400_001));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenContentAboveCursorHasTheMaximumLength() {
        final GitLabDuoChatCompletionsCreateCurrentFileBuilder builder =
                GitLabDuoChatCompletionsCreateCurrentFileBuilder.builder(
                                DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreateCurrentFile())
                        .contentAboveCursor("x".repeat(400_000));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenContentBelowCursorIsTooLong() {
        final GitLabDuoChatCompletionsCreateCurrentFileBuilder builder =
                GitLabDuoChatCompletionsCreateCurrentFileBuilder.builder(
                                DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreateCurrentFile())
                        .contentBelowCursor("x".repeat(400_001));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenContentBelowCursorHasTheMaximumLength() {
        final GitLabDuoChatCompletionsCreateCurrentFileBuilder builder =
                GitLabDuoChatCompletionsCreateCurrentFileBuilder.builder(
                                DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreateCurrentFile())
                        .contentBelowCursor("x".repeat(400_000));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenSelectedTextIsTooLong() {
        final GitLabDuoChatCompletionsCreateCurrentFileBuilder builder =
                GitLabDuoChatCompletionsCreateCurrentFileBuilder.builder(
                                DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreateCurrentFile())
                        .selectedText("x".repeat(400_001));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSelectedTextHasTheMaximumLength() {
        final GitLabDuoChatCompletionsCreateCurrentFileBuilder builder =
                GitLabDuoChatCompletionsCreateCurrentFileBuilder.builder(
                                DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreateCurrentFile())
                        .selectedText("x".repeat(400_000));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
