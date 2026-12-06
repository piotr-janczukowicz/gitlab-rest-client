package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoWorkflowCheckpointWritesBatchCreateCheckpointWriteBuilder {

    private String task;
    private int idx;
    private String channel;
    private String writeType;
    private String data;

    private GitLabDuoWorkflowCheckpointWritesBatchCreateCheckpointWriteBuilder() {}

    public static GitLabDuoWorkflowCheckpointWritesBatchCreateCheckpointWriteBuilder builder() {
        return new GitLabDuoWorkflowCheckpointWritesBatchCreateCheckpointWriteBuilder();
    }

    public static GitLabDuoWorkflowCheckpointWritesBatchCreateCheckpointWriteBuilder builder(final GitLabDuoWorkflowCheckpointWritesBatchCreateCheckpointWrite from) {
        return new GitLabDuoWorkflowCheckpointWritesBatchCreateCheckpointWriteBuilder()
                .task(from.task())
                .idx(from.idx())
                .channel(from.channel())
                .writeType(from.writeType())
                .data(from.data());
    }

    public GitLabDuoWorkflowCheckpointWritesBatchCreateCheckpointWriteBuilder task(final String task) {
        this.task = task;
        return this;
    }

    public GitLabDuoWorkflowCheckpointWritesBatchCreateCheckpointWriteBuilder idx(final int idx) {
        this.idx = idx;
        return this;
    }

    public GitLabDuoWorkflowCheckpointWritesBatchCreateCheckpointWriteBuilder channel(final String channel) {
        this.channel = channel;
        return this;
    }

    public GitLabDuoWorkflowCheckpointWritesBatchCreateCheckpointWriteBuilder writeType(final String writeType) {
        this.writeType = writeType;
        return this;
    }

    public GitLabDuoWorkflowCheckpointWritesBatchCreateCheckpointWriteBuilder data(final String data) {
        this.data = data;
        return this;
    }

    public GitLabDuoWorkflowCheckpointWritesBatchCreateCheckpointWrite build() {
        return new GitLabDuoWorkflowCheckpointWritesBatchCreateCheckpointWrite(task, idx, channel, writeType, data);
    }
}
