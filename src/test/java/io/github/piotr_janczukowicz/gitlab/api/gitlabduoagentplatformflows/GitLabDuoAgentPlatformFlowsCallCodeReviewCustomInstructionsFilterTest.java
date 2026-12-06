package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoAgentPlatformFlowsCallCodeReviewCustomInstructionsFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectIdIsNull() {
        final GitLabDuoAgentPlatformFlowsCallCodeReviewCustomInstructionsFilterBuilder builder =
                GitLabDuoAgentPlatformFlowsCallCodeReviewCustomInstructionsFilterBuilder.builder(
                                GitLabDuoAgentPlatformFlowsCallCodeReviewCustomInstructionsFilterBuilder.builder()
                                        .projectId("project_id")
                                        .mergeRequestIid(3_000_000_000L)
                                        .build())
                        .projectId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectId");
    }

    @Test
    void constructor_shouldRefuseBlank_whenProjectIdIsBlank() {
        final GitLabDuoAgentPlatformFlowsCallCodeReviewCustomInstructionsFilterBuilder builder =
                GitLabDuoAgentPlatformFlowsCallCodeReviewCustomInstructionsFilterBuilder.builder(
                                GitLabDuoAgentPlatformFlowsCallCodeReviewCustomInstructionsFilterBuilder.builder()
                                        .projectId("project_id")
                                        .mergeRequestIid(3_000_000_000L)
                                        .build())
                        .projectId(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("projectId");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabDuoAgentPlatformFlowsCallCodeReviewCustomInstructionsFilter filter =
                GitLabDuoAgentPlatformFlowsCallCodeReviewCustomInstructionsFilterBuilder.builder()
                        .projectId("project_id")
                        .mergeRequestIid(3_000_000_000L)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(Map.entry("project_id", "project_id"), Map.entry("merge_request_iid", "3000000000"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabDuoAgentPlatformFlowsCallCodeReviewCustomInstructionsFilter filter =
                GitLabDuoAgentPlatformFlowsCallCodeReviewCustomInstructionsFilter.of("project_id", 3_000_000_000L);

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(Map.entry("project_id", "project_id"), Map.entry("merge_request_iid", "3000000000"));
    }
}
