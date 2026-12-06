package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDuoWorkflowCheckpointWritesBatchCreateCheckpointWrite(
        String task, int idx, String channel, String writeType, String data) {
    public GitLabDuoWorkflowCheckpointWritesBatchCreateCheckpointWrite {
        requireNonNull(task, "task");
        requireNonNull(channel, "channel");
        requireNonNull(writeType, "writeType");
        requireNonNull(data, "data");
    }
}
