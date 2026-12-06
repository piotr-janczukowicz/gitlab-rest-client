package io.github.piotr_janczukowicz.gitlab.api.gitlabduochatcompletions;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DuoChatCompletionsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenDuoChatCompletionsCreateAdditionalContextIsCopied() {
        final GitLabDuoChatCompletionsCreateAdditionalContext fixture =
                DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreateAdditionalContext();

        assertThat(GitLabDuoChatCompletionsCreateAdditionalContextBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoChatCompletionsCreateCurrentFileIsCopied() {
        final GitLabDuoChatCompletionsCreateCurrentFile fixture =
                DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreateCurrentFile();

        assertThat(GitLabDuoChatCompletionsCreateCurrentFileBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoChatCompletionsCreatePayloadIsCopied() {
        final GitLabDuoChatCompletionsCreatePayload fixture =
                DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreatePayload();

        assertThat(GitLabDuoChatCompletionsCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
