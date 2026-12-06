package io.github.piotr_janczukowicz.gitlab.api.members;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupMembersCreateUserIdTest {

    @Test
    void of_shouldGiveIntegerValue() {
        final GitLabGroupMembersCreateUserId value = GitLabGroupMembersCreateUserId.of(2L);

        assertThat(value).isEqualTo(new GitLabGroupMembersCreateUserId.IntegerValue(2L));
    }

    @Test
    void of_shouldGiveText() {
        final GitLabGroupMembersCreateUserId value = GitLabGroupMembersCreateUserId.of("text");

        assertThat(value).isEqualTo(new GitLabGroupMembersCreateUserId.Text("text"));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabGroupMembersCreateUserId.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }
}
