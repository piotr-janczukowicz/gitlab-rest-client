package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoAgentPlatformFlowsListWorkflowsEventsFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabDuoAgentPlatformFlowsListWorkflowsEventsFilter filter =
                GitLabDuoAgentPlatformFlowsListWorkflowsEventsFilterBuilder.builder()
                        .eventType(GitLabDuoAgentPlatformFlowsListWorkflowsEventType.MAILBOX_MESSAGE)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("event_type", "mailbox_message"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabDuoAgentPlatformFlowsListWorkflowsEventsFilter filter =
                GitLabDuoAgentPlatformFlowsListWorkflowsEventsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
