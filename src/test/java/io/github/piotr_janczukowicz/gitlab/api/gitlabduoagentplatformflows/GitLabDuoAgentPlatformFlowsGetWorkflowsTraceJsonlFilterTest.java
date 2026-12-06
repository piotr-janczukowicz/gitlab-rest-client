package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoAgentPlatformFlowsGetWorkflowsTraceJsonlFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabDuoAgentPlatformFlowsGetWorkflowsTraceJsonlFilter filter =
                GitLabDuoAgentPlatformFlowsGetWorkflowsTraceJsonlFilterBuilder.builder()
                        .full(true)
                        .thread("thread")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("full", "true"), Map.entry("thread", "thread"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabDuoAgentPlatformFlowsGetWorkflowsTraceJsonlFilter filter =
                GitLabDuoAgentPlatformFlowsGetWorkflowsTraceJsonlFilterBuilder.builder()
                        .full(true)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("full", "true"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabDuoAgentPlatformFlowsGetWorkflowsTraceJsonlFilter filter =
                GitLabDuoAgentPlatformFlowsGetWorkflowsTraceJsonlFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
