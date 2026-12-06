package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointsByThreadTsFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenThreadTsIsNull() {
        final GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointsByThreadTsFilterBuilder builder =
                GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointsByThreadTsFilterBuilder.builder(
                                GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointsByThreadTsFilterBuilder.builder()
                                        .threadTs("thread_ts")
                                        .acceptCompressed(true)
                                        .build())
                        .threadTs(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("threadTs");
    }

    @Test
    void constructor_shouldRefuseBlank_whenThreadTsIsBlank() {
        final GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointsByThreadTsFilterBuilder builder =
                GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointsByThreadTsFilterBuilder.builder(
                                GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointsByThreadTsFilterBuilder.builder()
                                        .threadTs("thread_ts")
                                        .acceptCompressed(true)
                                        .build())
                        .threadTs(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("threadTs");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointsByThreadTsFilter filter =
                GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointsByThreadTsFilterBuilder.builder()
                        .threadTs("thread_ts")
                        .acceptCompressed(true)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("thread_ts", "thread_ts"), Map.entry("accept_compressed", "true"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointsByThreadTsFilter filter =
                GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointsByThreadTsFilter.of("thread_ts");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("thread_ts", "thread_ts"));
    }
}
