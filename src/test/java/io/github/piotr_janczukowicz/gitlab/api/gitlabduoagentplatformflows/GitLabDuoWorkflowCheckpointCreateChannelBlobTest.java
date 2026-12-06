package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabDuoWorkflowCheckpointCreateChannelBlobTest {

    private static GitLabDuoWorkflowCheckpointCreateChannelBlobBuilder valid() {
        return GitLabDuoWorkflowCheckpointCreateChannelBlobBuilder.builder(
                DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointCreateChannelBlob());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("channel", valid().channel(null)),
                Arguments.of("version", valid().version(null)),
                Arguments.of("writeType", valid().writeType(null)),
                Arguments.of("stepAction", valid().stepAction(null)),
                Arguments.of("data", valid().data(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabDuoWorkflowCheckpointCreateChannelBlobBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenChannelIsTooLong() {
        final GitLabDuoWorkflowCheckpointCreateChannelBlobBuilder builder =
                GitLabDuoWorkflowCheckpointCreateChannelBlobBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointCreateChannelBlob())
                        .channel("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenChannelHasTheMaximumLength() {
        final GitLabDuoWorkflowCheckpointCreateChannelBlobBuilder builder =
                GitLabDuoWorkflowCheckpointCreateChannelBlobBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointCreateChannelBlob())
                        .channel("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenVersionIsTooLong() {
        final GitLabDuoWorkflowCheckpointCreateChannelBlobBuilder builder =
                GitLabDuoWorkflowCheckpointCreateChannelBlobBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointCreateChannelBlob())
                        .version("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenVersionHasTheMaximumLength() {
        final GitLabDuoWorkflowCheckpointCreateChannelBlobBuilder builder =
                GitLabDuoWorkflowCheckpointCreateChannelBlobBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointCreateChannelBlob())
                        .version("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenWriteTypeIsTooLong() {
        final GitLabDuoWorkflowCheckpointCreateChannelBlobBuilder builder =
                GitLabDuoWorkflowCheckpointCreateChannelBlobBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointCreateChannelBlob())
                        .writeType("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenWriteTypeHasTheMaximumLength() {
        final GitLabDuoWorkflowCheckpointCreateChannelBlobBuilder builder =
                GitLabDuoWorkflowCheckpointCreateChannelBlobBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointCreateChannelBlob())
                        .writeType("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
