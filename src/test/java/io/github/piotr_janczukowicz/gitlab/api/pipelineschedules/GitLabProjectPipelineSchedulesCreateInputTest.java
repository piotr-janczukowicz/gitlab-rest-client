package io.github.piotr_janczukowicz.gitlab.api.pipelineschedules;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectPipelineSchedulesCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabProjectPipelineSchedulesCreateInputBuilder builder =
                GitLabProjectPipelineSchedulesCreateInputBuilder.builder(
                                PipelineSchedulesCatalogFixtures.projectPipelineSchedulesCreateInput())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenValueIsNull() {
        final GitLabProjectPipelineSchedulesCreateInputBuilder builder =
                GitLabProjectPipelineSchedulesCreateInputBuilder.builder(
                                PipelineSchedulesCatalogFixtures.projectPipelineSchedulesCreateInput())
                        .value(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }
}
