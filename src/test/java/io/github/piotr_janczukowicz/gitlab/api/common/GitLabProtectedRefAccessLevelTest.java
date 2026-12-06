package io.github.piotr_janczukowicz.gitlab.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProtectedRefAccessLevelTest extends AbstractOpenEnumTest<GitLabProtectedRefAccessLevel, Integer> {

    GitLabProtectedRefAccessLevelTest() {
        super(
                GitLabProtectedRefAccessLevel.class,
                GitLabProtectedRefAccessLevel::of,
                GitLabProtectedRefAccessLevel::value,
                -12_345,
                GitLabProtectedRefAccessLevel.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(GitLabProtectedRefAccessLevel.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalStateException.class).hasMessage("UNRECOGNIZED has no value");
    }
}
