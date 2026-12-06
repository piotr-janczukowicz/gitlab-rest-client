package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDuoAgentPlatformFlowsUpdateWorkflowPayload(
        String statusEvent, @Nullable String dropReason) {
    public GitLabDuoAgentPlatformFlowsUpdateWorkflowPayload {
        requireNonNull(statusEvent, "statusEvent");
        requireMaxLength(dropReason, 64, "dropReason");
    }
}
