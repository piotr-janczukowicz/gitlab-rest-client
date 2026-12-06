package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabAiDuoWorkflowsCheckpointBuilder {

    private Long id;
    private String threadTs;
    private String parentTs;
    private String checkpointNs;
    private Map<String, Object> checkpoint;
    private String compressedCheckpoint;
    private List<GitLabAiDuoWorkflowsCheckpointWrite> checkpointWrites;
    private Integer currentThread;
    private Map<String, Object> metadata;

    private GitLabAiDuoWorkflowsCheckpointBuilder() {}

    public static GitLabAiDuoWorkflowsCheckpointBuilder builder() {
        return new GitLabAiDuoWorkflowsCheckpointBuilder();
    }

    public static GitLabAiDuoWorkflowsCheckpointBuilder builder(final GitLabAiDuoWorkflowsCheckpoint from) {
        return new GitLabAiDuoWorkflowsCheckpointBuilder()
                .id(from.id())
                .threadTs(from.threadTs())
                .parentTs(from.parentTs())
                .checkpointNs(from.checkpointNs())
                .checkpoint(from.checkpoint())
                .compressedCheckpoint(from.compressedCheckpoint())
                .checkpointWrites(from.checkpointWrites())
                .currentThread(from.currentThread())
                .metadata(from.metadata());
    }

    public GitLabAiDuoWorkflowsCheckpointBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabAiDuoWorkflowsCheckpointBuilder threadTs(final String threadTs) {
        this.threadTs = threadTs;
        return this;
    }

    public GitLabAiDuoWorkflowsCheckpointBuilder parentTs(final String parentTs) {
        this.parentTs = parentTs;
        return this;
    }

    public GitLabAiDuoWorkflowsCheckpointBuilder checkpointNs(final String checkpointNs) {
        this.checkpointNs = checkpointNs;
        return this;
    }

    public GitLabAiDuoWorkflowsCheckpointBuilder checkpoint(final Map<String, Object> checkpoint) {
        this.checkpoint = checkpoint;
        return this;
    }

    public GitLabAiDuoWorkflowsCheckpointBuilder compressedCheckpoint(final String compressedCheckpoint) {
        this.compressedCheckpoint = compressedCheckpoint;
        return this;
    }

    public GitLabAiDuoWorkflowsCheckpointBuilder checkpointWrites(final List<GitLabAiDuoWorkflowsCheckpointWrite> checkpointWrites) {
        this.checkpointWrites = checkpointWrites;
        return this;
    }

    public GitLabAiDuoWorkflowsCheckpointBuilder currentThread(final Integer currentThread) {
        this.currentThread = currentThread;
        return this;
    }

    public GitLabAiDuoWorkflowsCheckpointBuilder metadata(final Map<String, Object> metadata) {
        this.metadata = metadata;
        return this;
    }

    public GitLabAiDuoWorkflowsCheckpoint build() {
        return new GitLabAiDuoWorkflowsCheckpoint(id, threadTs, parentTs, checkpointNs, checkpoint, compressedCheckpoint, checkpointWrites, currentThread, metadata);
    }
}
