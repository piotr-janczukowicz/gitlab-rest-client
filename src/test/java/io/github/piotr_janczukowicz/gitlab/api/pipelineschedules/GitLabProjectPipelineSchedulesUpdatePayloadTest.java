package io.github.piotr_janczukowicz.gitlab.api.pipelineschedules;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectPipelineSchedulesUpdatePayloadTest {

    @Test
    void constructor_shouldCopyInputs_whenSourceChanges() {
        final List<GitLabProjectPipelineSchedulesUpdateInput> source =
                new ArrayList<>(List.of(PipelineSchedulesCatalogFixtures.projectPipelineSchedulesUpdateInput()));
        final GitLabProjectPipelineSchedulesUpdatePayload value =
                GitLabProjectPipelineSchedulesUpdatePayloadBuilder.builder(
                                PipelineSchedulesCatalogFixtures.projectPipelineSchedulesUpdatePayload())
                        .inputs(source)
                        .build();

        source.clear();

        assertThat(value.inputs())
                .isEqualTo(List.of(PipelineSchedulesCatalogFixtures.projectPipelineSchedulesUpdateInput()));
    }
}
