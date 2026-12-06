package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoAgentPlatformFlowsResumeWorkflowPayloadTest {

    @Test
    void constructor_shouldRefuse_whenHumanMessageIsTooLong() {
        final GitLabDuoAgentPlatformFlowsResumeWorkflowPayloadBuilder builder =
                GitLabDuoAgentPlatformFlowsResumeWorkflowPayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsResumeWorkflowPayload())
                        .humanMessage("x".repeat(2001));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenHumanMessageHasTheMaximumLength() {
        final GitLabDuoAgentPlatformFlowsResumeWorkflowPayloadBuilder builder =
                GitLabDuoAgentPlatformFlowsResumeWorkflowPayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsResumeWorkflowPayload())
                        .humanMessage("x".repeat(2000));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
