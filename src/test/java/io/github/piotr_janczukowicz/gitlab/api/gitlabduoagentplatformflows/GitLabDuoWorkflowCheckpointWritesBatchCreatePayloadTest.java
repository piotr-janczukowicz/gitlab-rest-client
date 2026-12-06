package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoWorkflowCheckpointWritesBatchCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenThreadTsIsNull() {
        final GitLabDuoWorkflowCheckpointWritesBatchCreatePayloadBuilder builder =
                GitLabDuoWorkflowCheckpointWritesBatchCreatePayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointWritesBatchCreatePayload())
                        .threadTs(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("threadTs");
    }

    @Test
    void constructor_shouldRefuseNull_whenCheckpointWritesIsNull() {
        final GitLabDuoWorkflowCheckpointWritesBatchCreatePayloadBuilder builder =
                GitLabDuoWorkflowCheckpointWritesBatchCreatePayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointWritesBatchCreatePayload())
                        .checkpointWrites(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("checkpointWrites");
    }

    @Test
    void constructor_shouldCopyCheckpointWrites_whenSourceChanges() {
        final List<GitLabDuoWorkflowCheckpointWritesBatchCreateCheckpointWrite> source = new ArrayList<>(
                List.of(DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointWritesBatchCreateCheckpointWrite()));
        final GitLabDuoWorkflowCheckpointWritesBatchCreatePayload value =
                GitLabDuoWorkflowCheckpointWritesBatchCreatePayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointWritesBatchCreatePayload())
                        .checkpointWrites(source)
                        .build();

        source.clear();

        assertThat(value.checkpointWrites())
                .isEqualTo(List.of(
                        DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointWritesBatchCreateCheckpointWrite()));
    }
}
