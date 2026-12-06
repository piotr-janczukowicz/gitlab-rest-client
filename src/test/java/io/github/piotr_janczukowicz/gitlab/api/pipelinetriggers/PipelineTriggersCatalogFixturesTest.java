package io.github.piotr_janczukowicz.gitlab.api.pipelinetriggers;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PipelineTriggersCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectPipelineTriggersCreatePayloadIsCopied() {
        final GitLabProjectPipelineTriggersCreatePayload fixture =
                PipelineTriggersCatalogFixtures.projectPipelineTriggersCreatePayload();

        assertThat(GitLabProjectPipelineTriggersCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPipelineTriggersUpdatePayloadIsCopied() {
        final GitLabProjectPipelineTriggersUpdatePayload fixture =
                PipelineTriggersCatalogFixtures.projectPipelineTriggersUpdatePayload();

        assertThat(GitLabProjectPipelineTriggersUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTriggerIsCopied() {
        final GitLabTrigger fixture = PipelineTriggersCatalogFixtures.trigger();

        assertThat(GitLabTriggerBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
