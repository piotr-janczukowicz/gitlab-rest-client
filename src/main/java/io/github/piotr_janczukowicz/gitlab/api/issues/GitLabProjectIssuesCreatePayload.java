package io.github.piotr_janczukowicz.gitlab.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectIssuesCreatePayload(
        String title,
        @Nullable Instant createdAt,
        @Nullable Integer mergeRequestToResolveDiscussionsOf,
        @Nullable String discussionToResolve,
        @Nullable Long iid,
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
        @Nullable GitLabProjectIssuesCreateIssueType issueType,
        @Nullable GitLabProjectIssuesCreateSeverity severity,
        @Nullable Integer weight,
        @Nullable Long epicId,
        @Nullable Long epicIid) {
    public GitLabProjectIssuesCreatePayload {
        requireNonNull(title, "title");
        assigneeIds = ListUtils.copy(assigneeIds);
        requireMaxLength(milestone, 255, "milestone");
        labels = ListUtils.copy(labels);
        addLabels = ListUtils.copy(addLabels);
        removeLabels = ListUtils.copy(removeLabels);
        if (milestoneId != null && milestone != null) {
            throw new IllegalArgumentException("milestoneId and milestone must not both be given");
        }
        if (epicId != null && epicIid != null) {
            throw new IllegalArgumentException("epicId and epicIid must not both be given");
        }
    }
}
