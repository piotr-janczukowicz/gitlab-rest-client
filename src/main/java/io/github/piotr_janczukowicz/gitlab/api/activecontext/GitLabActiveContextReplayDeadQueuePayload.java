package io.github.piotr_janczukowicz.gitlab.api.activecontext;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabActiveContextReplayDeadQueuePayload(
        GitLabActiveContextReplayDeadQueueSourceQueue sourceQueue, String targetQueue) {
    public GitLabActiveContextReplayDeadQueuePayload {
        requireNonNull(sourceQueue, "sourceQueue");
        requireNonNull(targetQueue, "targetQueue");
    }
}
