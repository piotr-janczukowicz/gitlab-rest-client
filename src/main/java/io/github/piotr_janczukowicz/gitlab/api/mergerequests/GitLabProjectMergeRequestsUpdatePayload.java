package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireBetween;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectMergeRequestsUpdatePayload(
        @Nullable String title,
        @Nullable String targetBranch,
        @Nullable GitLabProjectMergeRequestsUpdateStateEvent stateEvent,
        @Nullable Boolean discussionLocked,
        @Nullable Integer lockVersion,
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
    public GitLabProjectMergeRequestsUpdatePayload {
        requireMinLength(title, 1, "title");
        requireMinLength(targetBranch, 1, "targetBranch");
        requireBetween(lockVersion, 0, 2_147_483_647, "lockVersion");
        assigneeIds = ListUtils.copy(assigneeIds);
        reviewerIds = ListUtils.copy(reviewerIds);
        labels = ListUtils.copy(labels);
        addLabels = ListUtils.copy(addLabels);
        removeLabels = ListUtils.copy(removeLabels);
        requireMaxLength(milestone, 255, "milestone");
        if (title == null
                && targetBranch == null
                && stateEvent == null
                && discussionLocked == null
                && assigneeId == null
                && assigneeIds == null
                && reviewerIds == null
                && description == null
                && labels == null
                && addLabels == null
                && removeLabels == null
                && milestoneId == null
                && milestone == null
                && removeSourceBranch == null
                && allowCollaboration == null
                && allowMaintainerToPush == null
                && squash == null
                && mergeAfter == null) {
            throw new IllegalArgumentException(
                    "at least one of title, targetBranch, stateEvent, discussionLocked, assigneeId, assigneeIds, reviewerIds, description, labels, addLabels, removeLabels, milestoneId, milestone, removeSourceBranch, allowCollaboration, allowMaintainerToPush, squash or mergeAfter is required");
        }
        if (milestoneId != null && milestone != null) {
            throw new IllegalArgumentException("milestoneId and milestone must not both be given");
        }
    }
}
