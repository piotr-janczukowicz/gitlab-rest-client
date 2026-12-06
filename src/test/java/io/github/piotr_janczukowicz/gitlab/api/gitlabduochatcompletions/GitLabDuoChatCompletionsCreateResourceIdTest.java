package io.github.piotr_janczukowicz.gitlab.api.gitlabduochatcompletions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoChatCompletionsCreateResourceIdTest {

    @Test
    void of_shouldGiveText() {
        final GitLabDuoChatCompletionsCreateResourceId value = GitLabDuoChatCompletionsCreateResourceId.of("text");

        assertThat(value).isEqualTo(new GitLabDuoChatCompletionsCreateResourceId.Text("text"));
    }

    @Test
    void of_shouldGiveIntegerValue() {
        final GitLabDuoChatCompletionsCreateResourceId value = GitLabDuoChatCompletionsCreateResourceId.of(2L);

        assertThat(value).isEqualTo(new GitLabDuoChatCompletionsCreateResourceId.IntegerValue(2L));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabDuoChatCompletionsCreateResourceId.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }
}
