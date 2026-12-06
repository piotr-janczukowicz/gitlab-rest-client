package io.github.piotr_janczukowicz.gitlab.api.epicissues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupEpicIssuesUpdateMoveBeforeIdTest {

    @Test
    void of_shouldGiveIntegerValue() {
        final GitLabGroupEpicIssuesUpdateMoveBeforeId value = GitLabGroupEpicIssuesUpdateMoveBeforeId.of(2L);

        assertThat(value).isEqualTo(new GitLabGroupEpicIssuesUpdateMoveBeforeId.IntegerValue(2L));
    }

    @Test
    void of_shouldGiveText() {
        final GitLabGroupEpicIssuesUpdateMoveBeforeId value = GitLabGroupEpicIssuesUpdateMoveBeforeId.of("text");

        assertThat(value).isEqualTo(new GitLabGroupEpicIssuesUpdateMoveBeforeId.Text("text"));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabGroupEpicIssuesUpdateMoveBeforeId.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }
}
