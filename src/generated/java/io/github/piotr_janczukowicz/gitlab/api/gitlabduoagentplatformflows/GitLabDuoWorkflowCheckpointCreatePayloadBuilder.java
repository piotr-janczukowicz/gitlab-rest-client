package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabDuoWorkflowCheckpointCreatePayloadBuilder {

    private String threadTs;
    private String parentTs;
    private String checkpointNs;
    private Map<String, Object> checkpoint;
    private String compressedCheckpoint;
    private Map<String, Object> metadata;
    private String modelMetadataJson;
    private String flowMetadataJson;
    private Integer currentThread;
    private List<String> channelKeys;
    private List<String> consumedMessageIds;
    private List<GitLabDuoWorkflowCheckpointCreateChannelBlob> channelBlobs;

    private GitLabDuoWorkflowCheckpointCreatePayloadBuilder() {}

    public static GitLabDuoWorkflowCheckpointCreatePayloadBuilder builder() {
        return new GitLabDuoWorkflowCheckpointCreatePayloadBuilder();
    }

    public static GitLabDuoWorkflowCheckpointCreatePayloadBuilder builder(final GitLabDuoWorkflowCheckpointCreatePayload from) {
        return new GitLabDuoWorkflowCheckpointCreatePayloadBuilder()
                .threadTs(from.threadTs())
                .parentTs(from.parentTs())
                .checkpointNs(from.checkpointNs())
                .checkpoint(from.checkpoint())
                .compressedCheckpoint(from.compressedCheckpoint())
                .metadata(from.metadata())
                .modelMetadataJson(from.modelMetadataJson())
                .flowMetadataJson(from.flowMetadataJson())
                .currentThread(from.currentThread())
                .channelKeys(from.channelKeys())
                .consumedMessageIds(from.consumedMessageIds())
                .channelBlobs(from.channelBlobs());
    }

    public GitLabDuoWorkflowCheckpointCreatePayloadBuilder threadTs(final String threadTs) {
        this.threadTs = threadTs;
        return this;
    }

    public GitLabDuoWorkflowCheckpointCreatePayloadBuilder parentTs(final String parentTs) {
        this.parentTs = parentTs;
        return this;
    }

    public GitLabDuoWorkflowCheckpointCreatePayloadBuilder checkpointNs(final String checkpointNs) {
        this.checkpointNs = checkpointNs;
        return this;
    }

    public GitLabDuoWorkflowCheckpointCreatePayloadBuilder checkpoint(final Map<String, Object> checkpoint) {
        this.checkpoint = checkpoint;
        return this;
    }

    public GitLabDuoWorkflowCheckpointCreatePayloadBuilder compressedCheckpoint(final String compressedCheckpoint) {
        this.compressedCheckpoint = compressedCheckpoint;
        return this;
    }

    public GitLabDuoWorkflowCheckpointCreatePayloadBuilder metadata(final Map<String, Object> metadata) {
        this.metadata = metadata;
        return this;
    }

    public GitLabDuoWorkflowCheckpointCreatePayloadBuilder modelMetadataJson(final String modelMetadataJson) {
        this.modelMetadataJson = modelMetadataJson;
        return this;
    }

    public GitLabDuoWorkflowCheckpointCreatePayloadBuilder flowMetadataJson(final String flowMetadataJson) {
        this.flowMetadataJson = flowMetadataJson;
        return this;
    }

    public GitLabDuoWorkflowCheckpointCreatePayloadBuilder currentThread(final Integer currentThread) {
        this.currentThread = currentThread;
        return this;
    }

    public GitLabDuoWorkflowCheckpointCreatePayloadBuilder channelKeys(final List<String> channelKeys) {
        this.channelKeys = channelKeys;
        return this;
    }

    public GitLabDuoWorkflowCheckpointCreatePayloadBuilder consumedMessageIds(final List<String> consumedMessageIds) {
        this.consumedMessageIds = consumedMessageIds;
        return this;
    }

    public GitLabDuoWorkflowCheckpointCreatePayloadBuilder channelBlobs(final List<GitLabDuoWorkflowCheckpointCreateChannelBlob> channelBlobs) {
        this.channelBlobs = channelBlobs;
        return this;
    }

    public GitLabDuoWorkflowCheckpointCreatePayload build() {
        return new GitLabDuoWorkflowCheckpointCreatePayload(threadTs, parentTs, checkpointNs, checkpoint, compressedCheckpoint, metadata, modelMetadataJson, flowMetadataJson, currentThread, channelKeys, consumedMessageIds, channelBlobs);
    }
}
