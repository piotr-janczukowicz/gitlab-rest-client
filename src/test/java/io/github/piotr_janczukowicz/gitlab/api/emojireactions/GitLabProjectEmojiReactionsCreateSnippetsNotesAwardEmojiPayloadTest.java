package io.github.piotr_janczukowicz.gitlab.api.emojireactions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectEmojiReactionsCreateSnippetsNotesAwardEmojiPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabProjectEmojiReactionsCreateSnippetsNotesAwardEmojiPayloadBuilder builder =
                GitLabProjectEmojiReactionsCreateSnippetsNotesAwardEmojiPayloadBuilder.builder(
                                EmojiReactionsCatalogFixtures
                                        .projectEmojiReactionsCreateSnippetsNotesAwardEmojiPayload())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }
}
