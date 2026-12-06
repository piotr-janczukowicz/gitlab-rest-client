package io.github.piotr_janczukowicz.gitlab.api.systemhooks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSystemHooksUpdateUrlVariablePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenValueIsNull() {
        final GitLabSystemHooksUpdateUrlVariablePayloadBuilder builder =
                GitLabSystemHooksUpdateUrlVariablePayloadBuilder.builder(
                                SystemHooksCatalogFixtures.systemHooksUpdateUrlVariablePayload())
                        .value(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }
}
