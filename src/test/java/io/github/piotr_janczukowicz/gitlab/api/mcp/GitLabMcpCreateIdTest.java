package io.github.piotr_janczukowicz.gitlab.api.mcp;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMcpCreateIdTest {

    @Test
    void of_shouldGiveIntegerValue() {
        final GitLabMcpCreateId value = GitLabMcpCreateId.of(2L);

        assertThat(value).isEqualTo(new GitLabMcpCreateId.IntegerValue(2L));
    }

    @Test
    void of_shouldGiveText() {
        final GitLabMcpCreateId value = GitLabMcpCreateId.of("text");

        assertThat(value).isEqualTo(new GitLabMcpCreateId.Text("text"));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabMcpCreateId.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }
}
