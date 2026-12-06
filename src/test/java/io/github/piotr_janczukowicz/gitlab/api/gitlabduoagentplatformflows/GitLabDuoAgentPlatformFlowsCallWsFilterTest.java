package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoAgentPlatformFlowsCallWsFilterTest {

    @Test
    void constructor_shouldRefuse_whenEnvironmentIsTooLong() {
        final GitLabDuoAgentPlatformFlowsCallWsFilterBuilder builder =
                GitLabDuoAgentPlatformFlowsCallWsFilterBuilder.builder(
                                GitLabDuoAgentPlatformFlowsCallWsFilterBuilder.builder()
                                        .workflowId("workflow_id")
                                        .environment("environment")
                                        .build())
                        .environment("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenEnvironmentHasTheMaximumLength() {
        final GitLabDuoAgentPlatformFlowsCallWsFilterBuilder builder =
                GitLabDuoAgentPlatformFlowsCallWsFilterBuilder.builder(
                                GitLabDuoAgentPlatformFlowsCallWsFilterBuilder.builder()
                                        .workflowId("workflow_id")
                                        .environment("environment")
                                        .build())
                        .environment("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabDuoAgentPlatformFlowsCallWsFilter filter = GitLabDuoAgentPlatformFlowsCallWsFilterBuilder.builder()
                .workflowId("workflow_id")
                .environment("environment")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(Map.entry("workflow_id", "workflow_id"), Map.entry("environment", "environment"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabDuoAgentPlatformFlowsCallWsFilter filter = GitLabDuoAgentPlatformFlowsCallWsFilterBuilder.builder()
                .workflowId("workflow_id")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("workflow_id", "workflow_id"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabDuoAgentPlatformFlowsCallWsFilter filter = GitLabDuoAgentPlatformFlowsCallWsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
