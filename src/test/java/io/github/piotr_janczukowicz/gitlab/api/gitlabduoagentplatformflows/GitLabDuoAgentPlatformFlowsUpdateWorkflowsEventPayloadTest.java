package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoAgentPlatformFlowsUpdateWorkflowsEventPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenEventStatusIsNull() {
        final GitLabDuoAgentPlatformFlowsUpdateWorkflowsEventPayloadBuilder builder =
                GitLabDuoAgentPlatformFlowsUpdateWorkflowsEventPayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsUpdateWorkflowsEventPayload())
                        .eventStatus(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("eventStatus");
    }
}
