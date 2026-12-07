package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoWorkflowCheckpointCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenThreadTsIsNull() {
        final GitLabDuoWorkflowCheckpointCreatePayloadBuilder builder =
                GitLabDuoWorkflowCheckpointCreatePayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointCreatePayload())
                        .threadTs(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("threadTs");
    }

    @Test
    void constructor_shouldRefuse_whenCheckpointNsIsTooLong() {
        final GitLabDuoWorkflowCheckpointCreatePayloadBuilder builder =
                GitLabDuoWorkflowCheckpointCreatePayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointCreatePayload())
                        .checkpointNs("x".repeat(4097));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenCheckpointNsHasTheMaximumLength() {
        final GitLabDuoWorkflowCheckpointCreatePayloadBuilder builder =
                GitLabDuoWorkflowCheckpointCreatePayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointCreatePayload())
                        .checkpointNs("x".repeat(4096));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveCheckpointNull_whenCheckpointIsNull() {
        final GitLabDuoWorkflowCheckpointCreatePayload value = GitLabDuoWorkflowCheckpointCreatePayloadBuilder.builder(
                        DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointCreatePayload())
                .checkpoint(null)
                .build();

        assertThat(value.checkpoint()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenCheckpointHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitLabDuoWorkflowCheckpointCreatePayload value = GitLabDuoWorkflowCheckpointCreatePayloadBuilder.builder(
                        DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointCreatePayload())
                .checkpoint(values)
                .build();

        assertThat(value.checkpoint()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyCheckpoint_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitLabDuoWorkflowCheckpointCreatePayload value = GitLabDuoWorkflowCheckpointCreatePayloadBuilder.builder(
                        DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointCreatePayload())
                .checkpoint(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.checkpoint()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldRefuseNull_whenMetadataIsNull() {
        final GitLabDuoWorkflowCheckpointCreatePayloadBuilder builder =
                GitLabDuoWorkflowCheckpointCreatePayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointCreatePayload())
                        .metadata(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("metadata");
    }

    @Test
    void constructor_shouldKeepANullValue_whenMetadataHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitLabDuoWorkflowCheckpointCreatePayload value = GitLabDuoWorkflowCheckpointCreatePayloadBuilder.builder(
                        DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointCreatePayload())
                .metadata(values)
                .build();

        assertThat(value.metadata()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyMetadata_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitLabDuoWorkflowCheckpointCreatePayload value = GitLabDuoWorkflowCheckpointCreatePayloadBuilder.builder(
                        DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointCreatePayload())
                .metadata(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.metadata()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldCopyChannelKeys_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabDuoWorkflowCheckpointCreatePayload value = GitLabDuoWorkflowCheckpointCreatePayloadBuilder.builder(
                        DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointCreatePayload())
                .channelKeys(source)
                .build();

        source.clear();

        assertThat(value.channelKeys()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuse_whenConsumedMessageIdsHasTooManyItems() {
        final GitLabDuoWorkflowCheckpointCreatePayloadBuilder builder =
                GitLabDuoWorkflowCheckpointCreatePayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointCreatePayload())
                        .consumedMessageIds(IntStream.rangeClosed(0, 100)
                                .mapToObj(i -> "item-" + i)
                                .toList());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveConsumedMessageIdsNull_whenConsumedMessageIdsIsNull() {
        final GitLabDuoWorkflowCheckpointCreatePayload value = GitLabDuoWorkflowCheckpointCreatePayloadBuilder.builder(
                        DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointCreatePayload())
                .consumedMessageIds(null)
                .build();

        assertThat(value.consumedMessageIds()).isNull();
    }

    @Test
    void constructor_shouldCopyConsumedMessageIds_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabDuoWorkflowCheckpointCreatePayload value = GitLabDuoWorkflowCheckpointCreatePayloadBuilder.builder(
                        DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointCreatePayload())
                .consumedMessageIds(source)
                .build();

        source.clear();

        assertThat(value.consumedMessageIds()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyChannelBlobs_whenSourceChanges() {
        final List<GitLabDuoWorkflowCheckpointCreateChannelBlob> source =
                new ArrayList<>(List.of(DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointCreateChannelBlob()));
        final GitLabDuoWorkflowCheckpointCreatePayload value = GitLabDuoWorkflowCheckpointCreatePayloadBuilder.builder(
                        DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointCreatePayload())
                .channelBlobs(source)
                .build();

        source.clear();

        assertThat(value.channelBlobs())
                .isEqualTo(List.of(DuoAgentPlatformFlowsCatalogFixtures.duoWorkflowCheckpointCreateChannelBlob()));
    }
}
