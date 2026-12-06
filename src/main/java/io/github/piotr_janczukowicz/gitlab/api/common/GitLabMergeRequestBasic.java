package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record GitLabMergeRequestBasic(
        @Nullable Long id,
        @Nullable Long iid,
        @Nullable Long projectId,
        @Nullable String title,
        @Nullable String description,
        @Nullable GitLabMergeRequestState state,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable GitLabUserBasic mergedBy,
        @Nullable GitLabUserBasic mergeUser,
        @Nullable Instant mergedAt,
        @Nullable GitLabUserBasic closedBy,
        @Nullable Instant closedAt,
        @Nullable String titleHtml,
        @Nullable String descriptionHtml,
        @Nullable String targetBranch,
        @Nullable String sourceBranch,
        @Nullable Integer userNotesCount,
        @Nullable Integer upvotes,
        @Nullable Integer downvotes,
        @Nullable GitLabMergeRequestAuthor author,
        @Nullable List<GitLabUserBasic> assignees,
        @Nullable GitLabUserBasic assignee,
        @Nullable List<GitLabUserBasic> reviewers,
        @Nullable Long sourceProjectId,
        @Nullable Long targetProjectId,
        @Nullable List<String> labels,
        @Nullable Boolean draft,
        @Nullable Boolean imported,
        @Nullable String importedFrom,
        @Deprecated @Nullable Boolean workInProgress,
        @Nullable GitLabMilestone milestone,
        @Nullable Boolean mergeWhenPipelineSucceeds,
        @Deprecated @Nullable String mergeStatus,
        @Nullable String detailedMergeStatus,
        @Nullable Instant mergeAfter,
        @Nullable String sha,
        @Nullable String mergeCommitSha,
        @Nullable String squashCommitSha,
        @Nullable Boolean discussionLocked,
        @Nullable Boolean shouldRemoveSourceBranch,
        @Nullable Boolean forceRemoveSourceBranch,
        @Nullable Instant preparedAt,
        @Nullable Boolean allowCollaboration,
        @Deprecated @Nullable Boolean allowMaintainerToPush,
        @Deprecated @Nullable String reference,
        @Nullable GitLabIssuableReferences references,
        @Nullable String webUrl,
        @Nullable GitLabIssuableTimeStats timeStats,
        @Nullable Boolean squash,
        @Nullable Boolean squashOnMerge,
        @Nullable GitLabTaskCompletionStatus taskCompletionStatus,
        @Nullable Boolean hasConflicts,
        @Nullable Boolean blockingDiscussionsResolved,
        @Deprecated @Nullable Integer approvalsBeforeMerge)
        implements GitLabProjectSearchListItem {}
