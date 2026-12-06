package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDuoWorkflowCheckpointWritesBatchCreatePayload(
        String threadTs, List<GitLabDuoWorkflowCheckpointWritesBatchCreateCheckpointWrite> checkpointWrites) {
    public GitLabDuoWorkflowCheckpointWritesBatchCreatePayload {
        requireNonNull(threadTs, "threadTs");
        checkpointWrites = ListUtils.copyOf(checkpointWrites, "checkpointWrites");
    }
}
