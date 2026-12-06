package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoAgentPlatformFlowsCreateWorkflowPayloadTest {

    @Test
    void constructor_shouldCopyAgentPrivileges_whenSourceChanges() {
        final List<Integer> source = new ArrayList<>(List.of(1));
        final GitLabDuoAgentPlatformFlowsCreateWorkflowPayload value =
                GitLabDuoAgentPlatformFlowsCreateWorkflowPayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateWorkflowPayload())
                        .agentPrivileges(source)
                        .build();

        source.clear();

        assertThat(value.agentPrivileges()).isEqualTo(List.of(1));
    }

    @Test
    void constructor_shouldCopyPreApprovedAgentPrivileges_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabDuoAgentPlatformFlowsCreateWorkflowPayload value =
                GitLabDuoAgentPlatformFlowsCreateWorkflowPayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateWorkflowPayload())
                        .preApprovedAgentPrivileges(source)
                        .build();

        source.clear();

        assertThat(value.preApprovedAgentPrivileges()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopyAdditionalContext_whenSourceChanges() {
        final List<GitLabDuoAgentPlatformFlowsCreateWorkflowAdditionalContext> source = new ArrayList<>(
                List.of(DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateWorkflowAdditionalContext()));
        final GitLabDuoAgentPlatformFlowsCreateWorkflowPayload value =
                GitLabDuoAgentPlatformFlowsCreateWorkflowPayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateWorkflowPayload())
                        .additionalContext(source)
                        .build();

        source.clear();

        assertThat(value.additionalContext())
                .isEqualTo(List.of(
                        DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateWorkflowAdditionalContext()));
    }
}
