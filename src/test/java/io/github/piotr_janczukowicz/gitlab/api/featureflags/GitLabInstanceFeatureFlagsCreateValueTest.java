package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabInstanceFeatureFlagsCreateValueTest {

    @Test
    void of_shouldGiveText() {
        final GitLabInstanceFeatureFlagsCreateValue value = GitLabInstanceFeatureFlagsCreateValue.of("text");

        assertThat(value).isEqualTo(new GitLabInstanceFeatureFlagsCreateValue.Text("text"));
    }

    @Test
    void of_shouldGiveIntegerValue() {
        final GitLabInstanceFeatureFlagsCreateValue value = GitLabInstanceFeatureFlagsCreateValue.of(2L);

        assertThat(value).isEqualTo(new GitLabInstanceFeatureFlagsCreateValue.IntegerValue(2L));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabInstanceFeatureFlagsCreateValue.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }
}
