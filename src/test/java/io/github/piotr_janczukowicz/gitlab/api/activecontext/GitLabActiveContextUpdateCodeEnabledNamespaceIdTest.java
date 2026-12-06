package io.github.piotr_janczukowicz.gitlab.api.activecontext;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabActiveContextUpdateCodeEnabledNamespaceIdTest {

    @Test
    void of_shouldGiveText() {
        final GitLabActiveContextUpdateCodeEnabledNamespaceId value =
                GitLabActiveContextUpdateCodeEnabledNamespaceId.of("text");

        assertThat(value).isEqualTo(new GitLabActiveContextUpdateCodeEnabledNamespaceId.Text("text"));
    }

    @Test
    void of_shouldGiveIntegerValue() {
        final GitLabActiveContextUpdateCodeEnabledNamespaceId value =
                GitLabActiveContextUpdateCodeEnabledNamespaceId.of(2L);

        assertThat(value).isEqualTo(new GitLabActiveContextUpdateCodeEnabledNamespaceId.IntegerValue(2L));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabActiveContextUpdateCodeEnabledNamespaceId.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }
}
