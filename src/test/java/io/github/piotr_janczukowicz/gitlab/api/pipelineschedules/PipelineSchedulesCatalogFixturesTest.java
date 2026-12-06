package io.github.piotr_janczukowicz.gitlab.api.pipelineschedules;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PipelineSchedulesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCiInputIsCopied() {
        final GitLabCiInput fixture = PipelineSchedulesCatalogFixtures.ciInput();

        assertThat(GitLabCiInputBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiPipelineScheduleIsCopied() {
        final GitLabCiPipelineSchedule fixture = PipelineSchedulesCatalogFixtures.ciPipelineSchedule();

        assertThat(GitLabCiPipelineScheduleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiPipelineScheduleDetailsIsCopied() {
        final GitLabCiPipelineScheduleDetails fixture = PipelineSchedulesCatalogFixtures.ciPipelineScheduleDetails();

        assertThat(GitLabCiPipelineScheduleDetailsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPipelineSchedulesCreateInputIsCopied() {
        final GitLabProjectPipelineSchedulesCreateInput fixture =
                PipelineSchedulesCatalogFixtures.projectPipelineSchedulesCreateInput();

        assertThat(GitLabProjectPipelineSchedulesCreateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPipelineSchedulesCreatePayloadIsCopied() {
        final GitLabProjectPipelineSchedulesCreatePayload fixture =
                PipelineSchedulesCatalogFixtures.projectPipelineSchedulesCreatePayload();

        assertThat(GitLabProjectPipelineSchedulesCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPipelineSchedulesCreateVariablePayloadIsCopied() {
        final GitLabProjectPipelineSchedulesCreateVariablePayload fixture =
                PipelineSchedulesCatalogFixtures.projectPipelineSchedulesCreateVariablePayload();

        assertThat(GitLabProjectPipelineSchedulesCreateVariablePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPipelineSchedulesListFilterIsCopied() {
        final GitLabProjectPipelineSchedulesListFilter fixture =
                PipelineSchedulesCatalogFixtures.projectPipelineSchedulesListFilter();

        assertThat(GitLabProjectPipelineSchedulesListFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPipelineSchedulesListPipelinesFilterIsCopied() {
        final GitLabProjectPipelineSchedulesListPipelinesFilter fixture =
                PipelineSchedulesCatalogFixtures.projectPipelineSchedulesListPipelinesFilter();

        assertThat(GitLabProjectPipelineSchedulesListPipelinesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPipelineSchedulesUpdateInputIsCopied() {
        final GitLabProjectPipelineSchedulesUpdateInput fixture =
                PipelineSchedulesCatalogFixtures.projectPipelineSchedulesUpdateInput();

        assertThat(GitLabProjectPipelineSchedulesUpdateInputBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPipelineSchedulesUpdatePayloadIsCopied() {
        final GitLabProjectPipelineSchedulesUpdatePayload fixture =
                PipelineSchedulesCatalogFixtures.projectPipelineSchedulesUpdatePayload();

        assertThat(GitLabProjectPipelineSchedulesUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPipelineSchedulesUpdateVariablePayloadIsCopied() {
        final GitLabProjectPipelineSchedulesUpdateVariablePayload fixture =
                PipelineSchedulesCatalogFixtures.projectPipelineSchedulesUpdateVariablePayload();

        assertThat(GitLabProjectPipelineSchedulesUpdateVariablePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
