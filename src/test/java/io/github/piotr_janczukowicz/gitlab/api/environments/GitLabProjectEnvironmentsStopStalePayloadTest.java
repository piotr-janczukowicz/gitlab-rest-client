package io.github.piotr_janczukowicz.gitlab.api.environments;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectEnvironmentsStopStalePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenBeforeIsNull() {
        final GitLabProjectEnvironmentsStopStalePayloadBuilder builder =
                GitLabProjectEnvironmentsStopStalePayloadBuilder.builder(
                                EnvironmentsCatalogFixtures.projectEnvironmentsStopStalePayload())
                        .before(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("before");
    }
}
