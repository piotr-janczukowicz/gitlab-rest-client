package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointFilter filter =
                GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointFilterBuilder.builder()
                        .acceptCompressed(true)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("accept_compressed", "true"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointFilter filter =
                GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
