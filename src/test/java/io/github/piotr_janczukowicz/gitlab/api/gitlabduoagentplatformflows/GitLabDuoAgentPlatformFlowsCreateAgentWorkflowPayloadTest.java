package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoAgentPlatformFlowsCreateAgentWorkflowPayloadTest {

    @Test
    void constructor_shouldCopyAdditionalContext_whenSourceChanges() {
        final List<GitLabDuoAgentPlatformFlowsCreateAgentWorkflowAdditionalContext> source = new ArrayList<>(List.of(
                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateAgentWorkflowAdditionalContext()));
        final GitLabDuoAgentPlatformFlowsCreateAgentWorkflowPayload value =
                GitLabDuoAgentPlatformFlowsCreateAgentWorkflowPayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateAgentWorkflowPayload())
                        .additionalContext(source)
                        .build();

        source.clear();

        assertThat(value.additionalContext())
                .isEqualTo(List.of(
                        DuoAgentPlatformFlowsCatalogFixtures
                                .duoAgentPlatformFlowsCreateAgentWorkflowAdditionalContext()));
    }
}
