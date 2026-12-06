package io.github.piotr_janczukowicz.gitlab.api.emojireactions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectEmojiReactionsCreateIssuesAwardEmojiPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabProjectEmojiReactionsCreateIssuesAwardEmojiPayloadBuilder builder =
                GitLabProjectEmojiReactionsCreateIssuesAwardEmojiPayloadBuilder.builder(
                                EmojiReactionsCatalogFixtures.projectEmojiReactionsCreateIssuesAwardEmojiPayload())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }
}
