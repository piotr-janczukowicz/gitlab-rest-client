package io.github.piotr_janczukowicz.gitlab.api.activecontext;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabActiveContextReplayDeadQueuePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenSourceQueueIsNull() {
        final GitLabActiveContextReplayDeadQueuePayloadBuilder builder =
                GitLabActiveContextReplayDeadQueuePayloadBuilder.builder(
                                ActiveContextCatalogFixtures.activeContextReplayDeadQueuePayload())
                        .sourceQueue(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("sourceQueue");
    }

    @Test
    void constructor_shouldRefuseNull_whenTargetQueueIsNull() {
        final GitLabActiveContextReplayDeadQueuePayloadBuilder builder =
                GitLabActiveContextReplayDeadQueuePayloadBuilder.builder(
                                ActiveContextCatalogFixtures.activeContextReplayDeadQueuePayload())
                        .targetQueue(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("targetQueue");
    }
}
