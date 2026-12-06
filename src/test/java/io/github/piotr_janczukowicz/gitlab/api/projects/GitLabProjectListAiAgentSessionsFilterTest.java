package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectListAiAgentSessionsFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectListAiAgentSessionsFilter filter = GitLabProjectListAiAgentSessionsFilterBuilder.builder()
                .agentType(GitLabProjectListAiAgentSessionsAgentType.CLAUDE_CODE)
                .status(GitLabProjectListAiAgentSessionsStatus.CREATED)
                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("agent_type", "claude-code"),
                        Map.entry("status", "created"),
                        Map.entry("created_after", "2026-01-01T00:00:00Z"),
                        Map.entry("created_before", "2026-01-01T00:00:00Z"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectListAiAgentSessionsFilter filter = GitLabProjectListAiAgentSessionsFilterBuilder.builder()
                .agentType(GitLabProjectListAiAgentSessionsAgentType.CLAUDE_CODE)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("agent_type", "claude-code"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectListAiAgentSessionsFilter filter = GitLabProjectListAiAgentSessionsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
