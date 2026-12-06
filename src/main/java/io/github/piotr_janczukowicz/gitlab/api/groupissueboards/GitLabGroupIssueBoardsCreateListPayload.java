package io.github.piotr_janczukowicz.gitlab.api.groupissueboards;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupIssueBoardsCreateListPayload(
        @Nullable Long labelId,
        @Nullable Long milestoneId,
        @Nullable Long iterationId,
        @Nullable Long assigneeId,
        @Nullable Long statusId) {
    public GitLabGroupIssueBoardsCreateListPayload {
        if ((labelId == null && milestoneId == null && iterationId == null && assigneeId == null && statusId == null)
                || (labelId != null && milestoneId != null)
                || (labelId != null && iterationId != null)
                || (labelId != null && assigneeId != null)
                || (labelId != null && statusId != null)
                || (milestoneId != null && iterationId != null)
                || (milestoneId != null && assigneeId != null)
                || (milestoneId != null && statusId != null)
                || (iterationId != null && assigneeId != null)
                || (iterationId != null && statusId != null)
                || (assigneeId != null && statusId != null)) {
            throw new IllegalArgumentException(
                    "exactly one of labelId, milestoneId, iterationId, assigneeId or statusId is required");
        }
    }
}
