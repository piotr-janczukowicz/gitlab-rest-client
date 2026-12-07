package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record GitLabWorkItem(
        @Nullable Long id,
        @Nullable Long iid,
        @Nullable Long projectId,
        @Nullable String title,
        @Nullable String description,
        @Nullable String state,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable Instant closedAt,
        @Nullable GitLabUserBasic closedBy,
        @Nullable List<String> labels,
        @Nullable GitLabMilestone milestone,
        @Nullable List<GitLabUserBasic> assignees,
        @Nullable GitLabUserBasic author,
        @Nullable String type,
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
        @JsonProperty("_links") @Nullable GitLabInstanceSearchListItemLinks links,
        @Nullable GitLabIssuableReferences references,
        @Nullable GitLabInstanceSearchListItemSeverity severity,
        @Nullable Boolean subscribed,
        @Nullable Long movedToId,
        @Nullable Boolean imported,
        @Nullable String importedFrom,
        @Nullable String serviceDeskReplyTo,
        @Deprecated @Nullable Long epicIid,
        @Nullable GitLabEpicBaseEntity epic,
        @Nullable GitLabIteration iteration,
        @Nullable String healthStatus)
        implements GitLabProjectSearchListItem {}
