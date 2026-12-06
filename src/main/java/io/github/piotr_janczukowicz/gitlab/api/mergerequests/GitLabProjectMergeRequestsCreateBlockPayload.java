package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectMergeRequestsCreateBlockPayload(
        @Nullable Long blockingMergeRequestId,
        @Nullable Long blockingMergeRequestIid,
        @Nullable GitLabProjectMergeRequestsCreateBlockBlockingProjectId blockingProjectId) {
    public GitLabProjectMergeRequestsCreateBlockPayload {
        if ((blockingMergeRequestId == null && blockingMergeRequestIid == null)
                || (blockingMergeRequestId != null && blockingMergeRequestIid != null)) {
            throw new IllegalArgumentException(
                    "exactly one of blockingMergeRequestId or blockingMergeRequestIid is required");
        }
    }
}
