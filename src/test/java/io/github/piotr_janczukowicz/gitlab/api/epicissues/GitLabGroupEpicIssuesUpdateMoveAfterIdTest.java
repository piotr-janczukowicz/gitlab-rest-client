package io.github.piotr_janczukowicz.gitlab.api.epicissues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupEpicIssuesUpdateMoveAfterIdTest {

    @Test
    void of_shouldGiveIntegerValue() {
        final GitLabGroupEpicIssuesUpdateMoveAfterId value = GitLabGroupEpicIssuesUpdateMoveAfterId.of(2L);

        assertThat(value).isEqualTo(new GitLabGroupEpicIssuesUpdateMoveAfterId.IntegerValue(2L));
    }

    @Test
    void of_shouldGiveText() {
        final GitLabGroupEpicIssuesUpdateMoveAfterId value = GitLabGroupEpicIssuesUpdateMoveAfterId.of("text");

        assertThat(value).isEqualTo(new GitLabGroupEpicIssuesUpdateMoveAfterId.Text("text"));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabGroupEpicIssuesUpdateMoveAfterId.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }
}
