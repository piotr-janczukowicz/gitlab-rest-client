package io.github.piotr_janczukowicz.gitlab.api.pipelineschedules;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectPipelineSchedulesUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabProjectPipelineSchedulesUpdateInputBuilder builder =
                GitLabProjectPipelineSchedulesUpdateInputBuilder.builder(
                                PipelineSchedulesCatalogFixtures.projectPipelineSchedulesUpdateInput())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenValueIsNull() {
        final GitLabProjectPipelineSchedulesUpdateInputBuilder builder =
                GitLabProjectPipelineSchedulesUpdateInputBuilder.builder(
                                PipelineSchedulesCatalogFixtures.projectPipelineSchedulesUpdateInput())
                        .value(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }
}
