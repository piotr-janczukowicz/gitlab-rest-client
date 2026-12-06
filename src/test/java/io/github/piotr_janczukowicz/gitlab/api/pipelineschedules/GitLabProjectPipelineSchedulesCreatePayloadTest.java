package io.github.piotr_janczukowicz.gitlab.api.pipelineschedules;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabProjectPipelineSchedulesCreatePayloadTest {

    private static GitLabProjectPipelineSchedulesCreatePayloadBuilder valid() {
        return GitLabProjectPipelineSchedulesCreatePayloadBuilder.builder(
                PipelineSchedulesCatalogFixtures.projectPipelineSchedulesCreatePayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("description", valid().description(null)),
                Arguments.of("ref", valid().ref(null)),
                Arguments.of("cron", valid().cron(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabProjectPipelineSchedulesCreatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenRefIsTooShort() {
        final GitLabProjectPipelineSchedulesCreatePayloadBuilder builder =
                GitLabProjectPipelineSchedulesCreatePayloadBuilder.builder(
                                PipelineSchedulesCatalogFixtures.projectPipelineSchedulesCreatePayload())
                        .ref("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenRefHasTheMinimumLength() {
        final GitLabProjectPipelineSchedulesCreatePayloadBuilder builder =
                GitLabProjectPipelineSchedulesCreatePayloadBuilder.builder(
                                PipelineSchedulesCatalogFixtures.projectPipelineSchedulesCreatePayload())
                        .ref("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldCopyInputs_whenSourceChanges() {
        final List<GitLabProjectPipelineSchedulesCreateInput> source =
                new ArrayList<>(List.of(PipelineSchedulesCatalogFixtures.projectPipelineSchedulesCreateInput()));
        final GitLabProjectPipelineSchedulesCreatePayload value =
                GitLabProjectPipelineSchedulesCreatePayloadBuilder.builder(
                                PipelineSchedulesCatalogFixtures.projectPipelineSchedulesCreatePayload())
                        .inputs(source)
                        .build();

        source.clear();

        assertThat(value.inputs())
                .isEqualTo(List.of(PipelineSchedulesCatalogFixtures.projectPipelineSchedulesCreateInput()));
    }
}
