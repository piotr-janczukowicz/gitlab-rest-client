package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilterTest {

    @Test
    void constructor_shouldRefuse_whenCheckpointNsIsTooLong() {
        final GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilterBuilder builder =
                GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilterBuilder.builder(
                                GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilterBuilder.builder()
                                        .acceptCompressed(true)
                                        .checkpointNs("checkpoint_ns")
                                        .channels(List.of("channel"))
                                        .build())
                        .checkpointNs("x".repeat(4097));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenCheckpointNsHasTheMaximumLength() {
        final GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilterBuilder builder =
                GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilterBuilder.builder(
                                GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilterBuilder.builder()
                                        .acceptCompressed(true)
                                        .checkpointNs("checkpoint_ns")
                                        .channels(List.of("channel"))
                                        .build())
                        .checkpointNs("x".repeat(4096));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenChannelsHasTooManyItems() {
        final GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilterBuilder builder =
                GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilterBuilder.builder(
                                GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilterBuilder.builder()
                                        .acceptCompressed(true)
                                        .checkpointNs("checkpoint_ns")
                                        .channels(List.of("channel"))
                                        .build())
                        .channels(IntStream.rangeClosed(0, 100)
                                .mapToObj(i -> "item-" + i)
                                .toList());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveChannelsNull_whenChannelsIsNull() {
        final GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilter value =
                GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilterBuilder.builder(
                                GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilterBuilder.builder()
                                        .acceptCompressed(true)
                                        .checkpointNs("checkpoint_ns")
                                        .channels(List.of("channel"))
                                        .build())
                        .channels(null)
                        .build();

        assertThat(value.channels()).isNull();
    }

    @Test
    void constructor_shouldCopyChannels_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilter value =
                GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilterBuilder.builder(
                                GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilterBuilder.builder()
                                        .acceptCompressed(true)
                                        .checkpointNs("checkpoint_ns")
                                        .channels(List.of("channel"))
                                        .build())
                        .channels(source)
                        .build();

        source.clear();

        assertThat(value.channels()).isEqualTo(List.of("item-0"));
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilter filter =
                GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilterBuilder.builder()
                        .acceptCompressed(true)
                        .checkpointNs("checkpoint_ns")
                        .channels(List.of("channel"))
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("accept_compressed", "true"),
                        Map.entry("checkpoint_ns", "checkpoint_ns"),
                        Map.entry("channels", "channel"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilter filter =
                GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilterBuilder.builder()
                        .acceptCompressed(true)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("accept_compressed", "true"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilter filter =
                GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }

    @Test
    void toQueryParameters_shouldJoinTheValues_whenChannelsHasTwo() {
        final GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilter filter =
                GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilterBuilder.builder(
                                GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilter.empty())
                        .channels(List.of("a", "b"))
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsEntry("channels", "a,b");
    }
}
