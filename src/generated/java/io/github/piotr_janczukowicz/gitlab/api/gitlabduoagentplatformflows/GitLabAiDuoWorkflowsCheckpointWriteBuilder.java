package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiDuoWorkflowsCheckpointWriteBuilder {

    private Long id;
    private String threadTs;
    private String task;
    private Integer idx;
    private String channel;
    private String writeType;
    private String data;

    private GitLabAiDuoWorkflowsCheckpointWriteBuilder() {}

    public static GitLabAiDuoWorkflowsCheckpointWriteBuilder builder() {
        return new GitLabAiDuoWorkflowsCheckpointWriteBuilder();
    }

    public static GitLabAiDuoWorkflowsCheckpointWriteBuilder builder(final GitLabAiDuoWorkflowsCheckpointWrite from) {
        return new GitLabAiDuoWorkflowsCheckpointWriteBuilder()
                .id(from.id())
                .threadTs(from.threadTs())
                .task(from.task())
                .idx(from.idx())
                .channel(from.channel())
                .writeType(from.writeType())
                .data(from.data());
    }

    public GitLabAiDuoWorkflowsCheckpointWriteBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabAiDuoWorkflowsCheckpointWriteBuilder threadTs(final String threadTs) {
        this.threadTs = threadTs;
        return this;
    }

    public GitLabAiDuoWorkflowsCheckpointWriteBuilder task(final String task) {
        this.task = task;
        return this;
    }

    public GitLabAiDuoWorkflowsCheckpointWriteBuilder idx(final Integer idx) {
        this.idx = idx;
        return this;
    }

    public GitLabAiDuoWorkflowsCheckpointWriteBuilder channel(final String channel) {
        this.channel = channel;
        return this;
    }

    public GitLabAiDuoWorkflowsCheckpointWriteBuilder writeType(final String writeType) {
        this.writeType = writeType;
        return this;
    }

    public GitLabAiDuoWorkflowsCheckpointWriteBuilder data(final String data) {
        this.data = data;
        return this;
    }

    public GitLabAiDuoWorkflowsCheckpointWrite build() {
        return new GitLabAiDuoWorkflowsCheckpointWrite(id, threadTs, task, idx, channel, writeType, data);
    }
}
