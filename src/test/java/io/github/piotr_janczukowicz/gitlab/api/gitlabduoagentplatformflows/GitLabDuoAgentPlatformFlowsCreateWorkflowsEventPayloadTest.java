package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoAgentPlatformFlowsCreateWorkflowsEventPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenEventTypeIsNull() {
        final GitLabDuoAgentPlatformFlowsCreateWorkflowsEventPayloadBuilder builder =
                GitLabDuoAgentPlatformFlowsCreateWorkflowsEventPayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateWorkflowsEventPayload())
                        .eventType(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("eventType");
    }

    @Test
    void constructor_shouldRefuseNull_whenMessageIsNull() {
        final GitLabDuoAgentPlatformFlowsCreateWorkflowsEventPayloadBuilder builder =
                GitLabDuoAgentPlatformFlowsCreateWorkflowsEventPayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateWorkflowsEventPayload())
                        .message(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("message");
    }

    @Test
    void constructor_shouldRefuse_whenCorrelationIdDoesNotMatchThePattern() {
        final GitLabDuoAgentPlatformFlowsCreateWorkflowsEventPayloadBuilder builder =
                GitLabDuoAgentPlatformFlowsCreateWorkflowsEventPayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateWorkflowsEventPayload())
                        .correlationId("x");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("correlationId");
    }
}
