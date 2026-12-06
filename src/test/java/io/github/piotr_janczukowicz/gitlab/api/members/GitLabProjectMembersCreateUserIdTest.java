package io.github.piotr_janczukowicz.gitlab.api.members;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectMembersCreateUserIdTest {

    @Test
    void of_shouldGiveIntegerValue() {
        final GitLabProjectMembersCreateUserId value = GitLabProjectMembersCreateUserId.of(2L);

        assertThat(value).isEqualTo(new GitLabProjectMembersCreateUserId.IntegerValue(2L));
    }

    @Test
    void of_shouldGiveText() {
        final GitLabProjectMembersCreateUserId value = GitLabProjectMembersCreateUserId.of("text");

        assertThat(value).isEqualTo(new GitLabProjectMembersCreateUserId.Text("text"));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabProjectMembersCreateUserId.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }
}
