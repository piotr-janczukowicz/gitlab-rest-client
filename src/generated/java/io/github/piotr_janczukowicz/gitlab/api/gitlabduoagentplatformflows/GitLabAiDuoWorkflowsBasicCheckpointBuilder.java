package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiDuoWorkflowsBasicCheckpointBuilder {

    private Long id;
    private String threadTs;
    private String parentTs;
    private String checkpointNs;

    private GitLabAiDuoWorkflowsBasicCheckpointBuilder() {}

    public static GitLabAiDuoWorkflowsBasicCheckpointBuilder builder() {
        return new GitLabAiDuoWorkflowsBasicCheckpointBuilder();
    }

    public static GitLabAiDuoWorkflowsBasicCheckpointBuilder builder(final GitLabAiDuoWorkflowsBasicCheckpoint from) {
        return new GitLabAiDuoWorkflowsBasicCheckpointBuilder()
                .id(from.id())
                .threadTs(from.threadTs())
                .parentTs(from.parentTs())
                .checkpointNs(from.checkpointNs());
    }

    public GitLabAiDuoWorkflowsBasicCheckpointBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabAiDuoWorkflowsBasicCheckpointBuilder threadTs(final String threadTs) {
        this.threadTs = threadTs;
        return this;
    }

    public GitLabAiDuoWorkflowsBasicCheckpointBuilder parentTs(final String parentTs) {
        this.parentTs = parentTs;
        return this;
    }

    public GitLabAiDuoWorkflowsBasicCheckpointBuilder checkpointNs(final String checkpointNs) {
        this.checkpointNs = checkpointNs;
        return this;
    }

    public GitLabAiDuoWorkflowsBasicCheckpoint build() {
        return new GitLabAiDuoWorkflowsBasicCheckpoint(id, threadTs, parentTs, checkpointNs);
    }
}
