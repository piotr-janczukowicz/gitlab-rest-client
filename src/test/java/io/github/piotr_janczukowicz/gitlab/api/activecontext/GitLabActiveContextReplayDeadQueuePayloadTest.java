package io.github.piotr_janczukowicz.gitlab.api.activecontext;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabActiveContextReplayDeadQueuePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenQueueIsNull() {
        final GitLabActiveContextReplayDeadQueuePayloadBuilder builder =
                GitLabActiveContextReplayDeadQueuePayloadBuilder.builder(
                                ActiveContextCatalogFixtures.activeContextReplayDeadQueuePayload())
                        .queue(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("queue");
    }
}
