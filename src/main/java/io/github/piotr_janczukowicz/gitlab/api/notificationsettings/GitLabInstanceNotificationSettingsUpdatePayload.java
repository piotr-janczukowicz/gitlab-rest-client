package io.github.piotr_janczukowicz.gitlab.api.notificationsettings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceNotificationSettingsUpdatePayload(
        @Nullable String level,
        @Nullable String notificationEmail,
        @Nullable Boolean newRelease,
        @Nullable Boolean newNote,
        @Nullable Boolean newIssue,
        @Nullable Boolean reopenIssue,
        @Nullable Boolean closeIssue,
        @Nullable Boolean reassignIssue,
        @Nullable Boolean issueDue,
        @Nullable Boolean newMergeRequest,
        @Nullable Boolean pushToMergeRequest,
        @Nullable Boolean reopenMergeRequest,
        @Nullable Boolean closeMergeRequest,
        @Nullable Boolean reassignMergeRequest,
        @Nullable Boolean changeReviewerMergeRequest,
        @Nullable Boolean mergeMergeRequest,
        @Nullable Boolean failedPipeline,
        @Nullable Boolean fixedPipeline,
        @Nullable Boolean successPipeline,
        @Nullable Boolean movedProject,
        @Nullable Boolean mergeWhenPipelineSucceeds,
        @Nullable Boolean newEpic,
        @Nullable Boolean serviceAccountFailedPipeline,
        @Nullable Boolean serviceAccountSuccessPipeline,
        @Nullable Boolean serviceAccountFixedPipeline,
        @Nullable Boolean approver) {}
