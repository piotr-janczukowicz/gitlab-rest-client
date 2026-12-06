package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoAgentPlatformFlowsUpdateWorkflowPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenStatusEventIsNull() {
        final GitLabDuoAgentPlatformFlowsUpdateWorkflowPayloadBuilder builder =
                GitLabDuoAgentPlatformFlowsUpdateWorkflowPayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsUpdateWorkflowPayload())
                        .statusEvent(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("statusEvent");
    }

    @Test
    void constructor_shouldRefuse_whenDropReasonIsTooLong() {
        final GitLabDuoAgentPlatformFlowsUpdateWorkflowPayloadBuilder builder =
                GitLabDuoAgentPlatformFlowsUpdateWorkflowPayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsUpdateWorkflowPayload())
                        .dropReason("x".repeat(65));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenDropReasonHasTheMaximumLength() {
        final GitLabDuoAgentPlatformFlowsUpdateWorkflowPayloadBuilder builder =
                GitLabDuoAgentPlatformFlowsUpdateWorkflowPayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsUpdateWorkflowPayload())
                        .dropReason("x".repeat(64));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
