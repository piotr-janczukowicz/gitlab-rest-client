package io.github.piotr_janczukowicz.gitlab.api.issuelinks;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabEpicBaseEntity;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabIssuableReferences;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabIssuableTimeStats;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabIssueState;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabIteration;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMilestone;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabTaskCompletionStatus;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabRelatedIssue(
        @Nullable Long id,
        @Nullable Long iid,
        @Nullable Long projectId,
        @Nullable String title,
        @Nullable String description,
        @Nullable GitLabIssueState state,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable Instant closedAt,
        @Nullable GitLabUserBasic closedBy,
        @Nullable List<String> labels,
        @Nullable GitLabMilestone milestone,
        @Nullable List<GitLabUserBasic> assignees,
        @Nullable GitLabUserBasic author,
        @Nullable GitLabRelatedIssueType type,
        @Nullable GitLabUserBasic assignee,
        @Nullable Integer userNotesCount,
        @Nullable Integer mergeRequestsCount,
        @Nullable Integer upvotes,
        @Nullable Integer downvotes,
        @Nullable LocalDate startDate,
        @Nullable LocalDate dueDate,
        @Nullable Boolean confidential,
        @Nullable Boolean discussionLocked,
        @Nullable String issueType,
        @Nullable String webUrl,
        @Nullable GitLabIssuableTimeStats timeStats,
        @Nullable GitLabTaskCompletionStatus taskCompletionStatus,
        @Nullable Integer weight,
        @Nullable Integer blockingIssuesCount,
        @Nullable Boolean hasTasks,
        @Nullable String taskStatus,
        @JsonProperty("_links") @Nullable GitLabRelatedIssueLinks links,
        @Nullable GitLabIssuableReferences references,
        @Nullable GitLabRelatedIssueSeverity severity,
        @Nullable Boolean subscribed,
        @Nullable Long movedToId,
        @Nullable Boolean imported,
        @Nullable String importedFrom,
        @Nullable String serviceDeskReplyTo,
        @Deprecated @Nullable Long epicIid,
        @Nullable GitLabEpicBaseEntity epic,
        @Nullable GitLabIteration iteration,
        @Nullable String healthStatus,
        @Nullable Long issueLinkId,
        @Nullable GitLabIssueLinkType linkType,
        @Nullable Instant linkCreatedAt,
        @Nullable Instant linkUpdatedAt) {}
