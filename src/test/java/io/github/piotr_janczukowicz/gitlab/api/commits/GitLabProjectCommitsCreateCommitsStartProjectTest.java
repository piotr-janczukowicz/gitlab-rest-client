package io.github.piotr_janczukowicz.gitlab.api.commits;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectCommitsCreateCommitsStartProjectTest {

    @Test
    void of_shouldGiveText() {
        final GitLabProjectCommitsCreateCommitsStartProject value =
                GitLabProjectCommitsCreateCommitsStartProject.of("text");

        assertThat(value).isEqualTo(new GitLabProjectCommitsCreateCommitsStartProject.Text("text"));
    }

    @Test
    void of_shouldGiveIntegerValue() {
        final GitLabProjectCommitsCreateCommitsStartProject value =
                GitLabProjectCommitsCreateCommitsStartProject.of(2L);

        assertThat(value).isEqualTo(new GitLabProjectCommitsCreateCommitsStartProject.IntegerValue(2L));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabProjectCommitsCreateCommitsStartProject.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }
}
