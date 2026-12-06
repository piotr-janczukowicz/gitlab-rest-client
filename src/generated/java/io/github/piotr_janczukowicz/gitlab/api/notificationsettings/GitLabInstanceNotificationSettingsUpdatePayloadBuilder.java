package io.github.piotr_janczukowicz.gitlab.api.notificationsettings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceNotificationSettingsUpdatePayloadBuilder {

    private String level;
    private String notificationEmail;
    private Boolean newRelease;
    private Boolean newNote;
    private Boolean newIssue;
    private Boolean reopenIssue;
    private Boolean closeIssue;
    private Boolean reassignIssue;
    private Boolean issueDue;
    private Boolean newMergeRequest;
    private Boolean pushToMergeRequest;
    private Boolean reopenMergeRequest;
    private Boolean closeMergeRequest;
    private Boolean reassignMergeRequest;
    private Boolean changeReviewerMergeRequest;
    private Boolean mergeMergeRequest;
    private Boolean failedPipeline;
    private Boolean fixedPipeline;
    private Boolean successPipeline;
    private Boolean movedProject;
    private Boolean mergeWhenPipelineSucceeds;
    private Boolean newEpic;
    private Boolean serviceAccountFailedPipeline;
    private Boolean serviceAccountSuccessPipeline;
    private Boolean serviceAccountFixedPipeline;
    private Boolean approver;

    private GitLabInstanceNotificationSettingsUpdatePayloadBuilder() {}

    public static GitLabInstanceNotificationSettingsUpdatePayloadBuilder builder() {
        return new GitLabInstanceNotificationSettingsUpdatePayloadBuilder();
    }

    public static GitLabInstanceNotificationSettingsUpdatePayloadBuilder builder(final GitLabInstanceNotificationSettingsUpdatePayload from) {
        return new GitLabInstanceNotificationSettingsUpdatePayloadBuilder()
                .level(from.level())
                .notificationEmail(from.notificationEmail())
                .newRelease(from.newRelease())
                .newNote(from.newNote())
                .newIssue(from.newIssue())
                .reopenIssue(from.reopenIssue())
                .closeIssue(from.closeIssue())
                .reassignIssue(from.reassignIssue())
                .issueDue(from.issueDue())
                .newMergeRequest(from.newMergeRequest())
                .pushToMergeRequest(from.pushToMergeRequest())
                .reopenMergeRequest(from.reopenMergeRequest())
                .closeMergeRequest(from.closeMergeRequest())
                .reassignMergeRequest(from.reassignMergeRequest())
                .changeReviewerMergeRequest(from.changeReviewerMergeRequest())
                .mergeMergeRequest(from.mergeMergeRequest())
                .failedPipeline(from.failedPipeline())
                .fixedPipeline(from.fixedPipeline())
                .successPipeline(from.successPipeline())
                .movedProject(from.movedProject())
                .mergeWhenPipelineSucceeds(from.mergeWhenPipelineSucceeds())
                .newEpic(from.newEpic())
                .serviceAccountFailedPipeline(from.serviceAccountFailedPipeline())
                .serviceAccountSuccessPipeline(from.serviceAccountSuccessPipeline())
                .serviceAccountFixedPipeline(from.serviceAccountFixedPipeline())
                .approver(from.approver());
    }

    public GitLabInstanceNotificationSettingsUpdatePayloadBuilder level(final String level) {
        this.level = level;
        return this;
    }

    public GitLabInstanceNotificationSettingsUpdatePayloadBuilder notificationEmail(final String notificationEmail) {
        this.notificationEmail = notificationEmail;
        return this;
    }

    public GitLabInstanceNotificationSettingsUpdatePayloadBuilder newRelease(final Boolean newRelease) {
        this.newRelease = newRelease;
        return this;
    }

    public GitLabInstanceNotificationSettingsUpdatePayloadBuilder newNote(final Boolean newNote) {
        this.newNote = newNote;
        return this;
    }

    public GitLabInstanceNotificationSettingsUpdatePayloadBuilder newIssue(final Boolean newIssue) {
        this.newIssue = newIssue;
        return this;
    }

    public GitLabInstanceNotificationSettingsUpdatePayloadBuilder reopenIssue(final Boolean reopenIssue) {
        this.reopenIssue = reopenIssue;
        return this;
    }

    public GitLabInstanceNotificationSettingsUpdatePayloadBuilder closeIssue(final Boolean closeIssue) {
        this.closeIssue = closeIssue;
        return this;
    }

    public GitLabInstanceNotificationSettingsUpdatePayloadBuilder reassignIssue(final Boolean reassignIssue) {
        this.reassignIssue = reassignIssue;
        return this;
    }

    public GitLabInstanceNotificationSettingsUpdatePayloadBuilder issueDue(final Boolean issueDue) {
        this.issueDue = issueDue;
        return this;
    }

    public GitLabInstanceNotificationSettingsUpdatePayloadBuilder newMergeRequest(final Boolean newMergeRequest) {
        this.newMergeRequest = newMergeRequest;
        return this;
    }

    public GitLabInstanceNotificationSettingsUpdatePayloadBuilder pushToMergeRequest(final Boolean pushToMergeRequest) {
        this.pushToMergeRequest = pushToMergeRequest;
        return this;
    }

    public GitLabInstanceNotificationSettingsUpdatePayloadBuilder reopenMergeRequest(final Boolean reopenMergeRequest) {
        this.reopenMergeRequest = reopenMergeRequest;
        return this;
    }

    public GitLabInstanceNotificationSettingsUpdatePayloadBuilder closeMergeRequest(final Boolean closeMergeRequest) {
        this.closeMergeRequest = closeMergeRequest;
        return this;
    }

    public GitLabInstanceNotificationSettingsUpdatePayloadBuilder reassignMergeRequest(final Boolean reassignMergeRequest) {
        this.reassignMergeRequest = reassignMergeRequest;
        return this;
    }

    public GitLabInstanceNotificationSettingsUpdatePayloadBuilder changeReviewerMergeRequest(final Boolean changeReviewerMergeRequest) {
        this.changeReviewerMergeRequest = changeReviewerMergeRequest;
        return this;
    }

    public GitLabInstanceNotificationSettingsUpdatePayloadBuilder mergeMergeRequest(final Boolean mergeMergeRequest) {
        this.mergeMergeRequest = mergeMergeRequest;
        return this;
    }

    public GitLabInstanceNotificationSettingsUpdatePayloadBuilder failedPipeline(final Boolean failedPipeline) {
        this.failedPipeline = failedPipeline;
        return this;
    }

    public GitLabInstanceNotificationSettingsUpdatePayloadBuilder fixedPipeline(final Boolean fixedPipeline) {
        this.fixedPipeline = fixedPipeline;
        return this;
    }

    public GitLabInstanceNotificationSettingsUpdatePayloadBuilder successPipeline(final Boolean successPipeline) {
        this.successPipeline = successPipeline;
        return this;
    }

    public GitLabInstanceNotificationSettingsUpdatePayloadBuilder movedProject(final Boolean movedProject) {
        this.movedProject = movedProject;
        return this;
    }

    public GitLabInstanceNotificationSettingsUpdatePayloadBuilder mergeWhenPipelineSucceeds(final Boolean mergeWhenPipelineSucceeds) {
        this.mergeWhenPipelineSucceeds = mergeWhenPipelineSucceeds;
        return this;
    }

    public GitLabInstanceNotificationSettingsUpdatePayloadBuilder newEpic(final Boolean newEpic) {
        this.newEpic = newEpic;
        return this;
    }

    public GitLabInstanceNotificationSettingsUpdatePayloadBuilder serviceAccountFailedPipeline(final Boolean serviceAccountFailedPipeline) {
        this.serviceAccountFailedPipeline = serviceAccountFailedPipeline;
        return this;
    }

    public GitLabInstanceNotificationSettingsUpdatePayloadBuilder serviceAccountSuccessPipeline(final Boolean serviceAccountSuccessPipeline) {
        this.serviceAccountSuccessPipeline = serviceAccountSuccessPipeline;
        return this;
    }

    public GitLabInstanceNotificationSettingsUpdatePayloadBuilder serviceAccountFixedPipeline(final Boolean serviceAccountFixedPipeline) {
        this.serviceAccountFixedPipeline = serviceAccountFixedPipeline;
        return this;
    }

    public GitLabInstanceNotificationSettingsUpdatePayloadBuilder approver(final Boolean approver) {
        this.approver = approver;
        return this;
    }

    public GitLabInstanceNotificationSettingsUpdatePayload build() {
        return new GitLabInstanceNotificationSettingsUpdatePayload(level, notificationEmail, newRelease, newNote, newIssue, reopenIssue, closeIssue, reassignIssue, issueDue, newMergeRequest, pushToMergeRequest, reopenMergeRequest, closeMergeRequest, reassignMergeRequest, changeReviewerMergeRequest, mergeMergeRequest, failedPipeline, fixedPipeline, successPipeline, movedProject, mergeWhenPipelineSucceeds, newEpic, serviceAccountFailedPipeline, serviceAccountSuccessPipeline, serviceAccountFixedPipeline, approver);
    }
}
