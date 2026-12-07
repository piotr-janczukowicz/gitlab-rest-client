package io.github.piotr_janczukowicz.gitlab.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireBetween;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectIssuesUpdatePayload(
        @Nullable String title,
        @Nullable Instant updatedAt,
        @Nullable GitLabProjectIssuesUpdateStateEvent stateEvent,
        @Nullable Integer lockVersion,
        @Nullable String description,
        @Nullable List<Long> assigneeIds,
        @Deprecated @Nullable Long assigneeId,
        @Nullable Long milestoneId,
        @Nullable String milestone,
        @Nullable List<String> labels,
        @Nullable List<String> addLabels,
        @Nullable List<String> removeLabels,

        @Nullable LocalDate dueDate,
        @Nullable LocalDate startDate,
        @Nullable Boolean confidential,
        @Nullable Boolean discussionLocked,
        @Nullable GitLabProjectIssuesUpdateIssueType issueType,
        @Nullable GitLabProjectIssuesUpdateSeverity severity,
        @Nullable Integer weight,
        @Nullable Long epicId,
        @Nullable Long epicIid,

        @Nullable Instant createdAt) {
    public GitLabProjectIssuesUpdatePayload {
        requireBetween(lockVersion, 0, 2_147_483_647, "lockVersion");
        assigneeIds = ListUtils.copy(assigneeIds);
        requireMaxLength(milestone, 255, "milestone");
        labels = ListUtils.copy(labels);
        addLabels = ListUtils.copy(addLabels);
        removeLabels = ListUtils.copy(removeLabels);
        if (title == null
                && stateEvent == null
                && description == null
                && assigneeIds == null
                && assigneeId == null
                && milestoneId == null
                && milestone == null
                && labels == null
                && addLabels == null
                && removeLabels == null
                && dueDate == null
                && startDate == null
                && confidential == null
                && discussionLocked == null
                && issueType == null
                && severity == null
                && weight == null
                && epicId == null
                && epicIid == null
                && createdAt == null) {
            throw new IllegalArgumentException(
                    "at least one of title, stateEvent, description, assigneeIds, assigneeId, milestoneId, milestone, labels, addLabels, removeLabels, dueDate, startDate, confidential, discussionLocked, issueType, severity, weight, epicId, epicIid or createdAt is required");
        }
        if (milestoneId != null && milestone != null) {
            throw new IllegalArgumentException("milestoneId and milestone must not both be given");
        }
        if (epicId != null && epicIid != null) {
            throw new IllegalArgumentException("epicId and epicIid must not both be given");
        }
    }
}
