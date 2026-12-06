package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDuoWorkflowCheckpointCreateChannelBlob(
        String channel,
        String version,
        String writeType,
        GitLabDuoWorkflowCheckpointCreateChannelBlobStepAction stepAction,
        String data) {
    public GitLabDuoWorkflowCheckpointCreateChannelBlob {
        requireNonNull(channel, "channel");
        requireMaxLength(channel, 255, "channel");
        requireNonNull(version, "version");
        requireMaxLength(version, 255, "version");
        requireNonNull(writeType, "writeType");
        requireMaxLength(writeType, 255, "writeType");
        requireNonNull(stepAction, "stepAction");
        requireNonNull(data, "data");
        requireMaxLength(data, 1_398_104, "data");
    }
}
