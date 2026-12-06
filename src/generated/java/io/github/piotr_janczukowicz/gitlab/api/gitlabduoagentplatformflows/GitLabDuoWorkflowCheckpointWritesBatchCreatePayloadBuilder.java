package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabDuoWorkflowCheckpointWritesBatchCreatePayloadBuilder {

    private String threadTs;
    private List<GitLabDuoWorkflowCheckpointWritesBatchCreateCheckpointWrite> checkpointWrites;

    private GitLabDuoWorkflowCheckpointWritesBatchCreatePayloadBuilder() {}

    public static GitLabDuoWorkflowCheckpointWritesBatchCreatePayloadBuilder builder() {
        return new GitLabDuoWorkflowCheckpointWritesBatchCreatePayloadBuilder();
    }

    public static GitLabDuoWorkflowCheckpointWritesBatchCreatePayloadBuilder builder(final GitLabDuoWorkflowCheckpointWritesBatchCreatePayload from) {
        return new GitLabDuoWorkflowCheckpointWritesBatchCreatePayloadBuilder()
                .threadTs(from.threadTs())
                .checkpointWrites(from.checkpointWrites());
    }

    public GitLabDuoWorkflowCheckpointWritesBatchCreatePayloadBuilder threadTs(final String threadTs) {
        this.threadTs = threadTs;
        return this;
    }

    public GitLabDuoWorkflowCheckpointWritesBatchCreatePayloadBuilder checkpointWrites(final List<GitLabDuoWorkflowCheckpointWritesBatchCreateCheckpointWrite> checkpointWrites) {
        this.checkpointWrites = checkpointWrites;
        return this;
    }

    public GitLabDuoWorkflowCheckpointWritesBatchCreatePayload build() {
        return new GitLabDuoWorkflowCheckpointWritesBatchCreatePayload(threadTs, checkpointWrites);
    }
}
