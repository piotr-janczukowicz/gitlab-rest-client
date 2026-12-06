package io.github.piotr_janczukowicz.gitlab.api.pipelinetriggers;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectPipelineTriggersCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenDescriptionIsNull() {
        final GitLabProjectPipelineTriggersCreatePayloadBuilder builder =
                GitLabProjectPipelineTriggersCreatePayloadBuilder.builder(
                                PipelineTriggersCatalogFixtures.projectPipelineTriggersCreatePayload())
                        .description(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("description");
    }
}
