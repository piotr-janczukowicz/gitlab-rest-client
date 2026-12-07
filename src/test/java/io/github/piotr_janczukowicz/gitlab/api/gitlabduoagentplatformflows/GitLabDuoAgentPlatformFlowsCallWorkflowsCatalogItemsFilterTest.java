package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsFilter filter =
                GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsFilterBuilder.builder()
                        .requestedSchema(GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsRequestedSchema.N_1)
                        .workspaceAgents(true)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("requested_schema", "1"), Map.entry("workspace_agents", "true"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsFilter filter =
                GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsFilterBuilder.builder()
                        .requestedSchema(GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsRequestedSchema.N_1)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("requested_schema", "1"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsFilter filter =
                GitLabDuoAgentPlatformFlowsCallWorkflowsCatalogItemsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
