package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoAgentPlatformFlowsListWorkflowsCapsulesFilterTest {

    @Test
    void constructor_shouldRefuse_whenThreadTsIsTooLong() {
        final GitLabDuoAgentPlatformFlowsListWorkflowsCapsulesFilterBuilder builder =
                GitLabDuoAgentPlatformFlowsListWorkflowsCapsulesFilterBuilder.builder(
                                GitLabDuoAgentPlatformFlowsListWorkflowsCapsulesFilterBuilder.builder()
                                        .threadTs("thread_ts")
                                        .build())
                        .threadTs("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenThreadTsHasTheMaximumLength() {
        final GitLabDuoAgentPlatformFlowsListWorkflowsCapsulesFilterBuilder builder =
                GitLabDuoAgentPlatformFlowsListWorkflowsCapsulesFilterBuilder.builder(
                                GitLabDuoAgentPlatformFlowsListWorkflowsCapsulesFilterBuilder.builder()
                                        .threadTs("thread_ts")
                                        .build())
                        .threadTs("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabDuoAgentPlatformFlowsListWorkflowsCapsulesFilter filter =
                GitLabDuoAgentPlatformFlowsListWorkflowsCapsulesFilterBuilder.builder()
                        .threadTs("thread_ts")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("thread_ts", "thread_ts"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabDuoAgentPlatformFlowsListWorkflowsCapsulesFilter filter =
                GitLabDuoAgentPlatformFlowsListWorkflowsCapsulesFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
