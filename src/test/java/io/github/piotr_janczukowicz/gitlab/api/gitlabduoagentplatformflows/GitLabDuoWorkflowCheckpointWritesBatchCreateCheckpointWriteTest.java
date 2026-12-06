package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabDuoWorkflowCheckpointWritesBatchCreateCheckpointWriteTest {

    private static GitLabDuoWorkflowCheckpointWritesBatchCreateCheckpointWriteBuilder valid() {
        return GitLabDuoWorkflowCheckpointWritesBatchCreateCheckpointWriteBuilder.builder(
                DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointWritesBatchCreateCheckpointWrite());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("task", valid().task(null)),
                Arguments.of("channel", valid().channel(null)),
                Arguments.of("writeType", valid().writeType(null)),
                Arguments.of("data", valid().data(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabDuoWorkflowCheckpointWritesBatchCreateCheckpointWriteBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
