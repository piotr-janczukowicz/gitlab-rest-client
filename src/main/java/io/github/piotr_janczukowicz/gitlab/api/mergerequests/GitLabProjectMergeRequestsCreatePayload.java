package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectMergeRequestsCreatePayload(
        String title,
        String sourceBranch,
        String targetBranch,
        @Nullable Long targetProjectId,
        @Nullable Long assigneeId,
        @Nullable List<Long> assigneeIds,
        @Nullable List<Long> reviewerIds,
        @Nullable String description,
        @Nullable List<String> labels,
        @Nullable List<String> addLabels,
        @Nullable List<String> removeLabels,
        @Nullable Long milestoneId,
        @Nullable String milestone,
        @Nullable Boolean removeSourceBranch,
        @Nullable Boolean allowCollaboration,
        @Deprecated @Nullable Boolean allowMaintainerToPush,
        @Nullable Boolean squash,
        @Nullable Instant mergeAfter,
        @Deprecated @Nullable Integer approvalsBeforeMerge) {
    public GitLabProjectMergeRequestsCreatePayload {
        requireNonNull(title, "title");
        requireNonNull(sourceBranch, "sourceBranch");
        requireNonNull(targetBranch, "targetBranch");
        assigneeIds = ListUtils.copy(assigneeIds);
        reviewerIds = ListUtils.copy(reviewerIds);
        labels = ListUtils.copy(labels);
        addLabels = ListUtils.copy(addLabels);
        removeLabels = ListUtils.copy(removeLabels);
        requireMaxLength(milestone, 255, "milestone");
        if (milestoneId != null && milestone != null) {
            throw new IllegalArgumentException("milestoneId and milestone must not both be given");
        }
    }
}
