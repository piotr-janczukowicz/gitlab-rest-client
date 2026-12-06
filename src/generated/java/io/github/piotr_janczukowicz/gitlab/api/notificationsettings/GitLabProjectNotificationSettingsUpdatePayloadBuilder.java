package io.github.piotr_janczukowicz.gitlab.api.notificationsettings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectNotificationSettingsUpdatePayloadBuilder {

    private String level;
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
    private Boolean approver;
    private Boolean serviceAccountFailedPipeline;
    private Boolean serviceAccountSuccessPipeline;
    private Boolean serviceAccountFixedPipeline;

    private GitLabProjectNotificationSettingsUpdatePayloadBuilder() {}

    public static GitLabProjectNotificationSettingsUpdatePayloadBuilder builder() {
        return new GitLabProjectNotificationSettingsUpdatePayloadBuilder();
    }

    public static GitLabProjectNotificationSettingsUpdatePayloadBuilder builder(final GitLabProjectNotificationSettingsUpdatePayload from) {
        return new GitLabProjectNotificationSettingsUpdatePayloadBuilder()
                .level(from.level())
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
                .approver(from.approver())
                .serviceAccountFailedPipeline(from.serviceAccountFailedPipeline())
                .serviceAccountSuccessPipeline(from.serviceAccountSuccessPipeline())
                .serviceAccountFixedPipeline(from.serviceAccountFixedPipeline());
    }

    public GitLabProjectNotificationSettingsUpdatePayloadBuilder level(final String level) {
        this.level = level;
        return this;
    }

    public GitLabProjectNotificationSettingsUpdatePayloadBuilder newRelease(final Boolean newRelease) {
        this.newRelease = newRelease;
        return this;
    }

    public GitLabProjectNotificationSettingsUpdatePayloadBuilder newNote(final Boolean newNote) {
        this.newNote = newNote;
        return this;
    }

    public GitLabProjectNotificationSettingsUpdatePayloadBuilder newIssue(final Boolean newIssue) {
        this.newIssue = newIssue;
        return this;
    }

    public GitLabProjectNotificationSettingsUpdatePayloadBuilder reopenIssue(final Boolean reopenIssue) {
        this.reopenIssue = reopenIssue;
        return this;
    }

    public GitLabProjectNotificationSettingsUpdatePayloadBuilder closeIssue(final Boolean closeIssue) {
        this.closeIssue = closeIssue;
        return this;
    }

    public GitLabProjectNotificationSettingsUpdatePayloadBuilder reassignIssue(final Boolean reassignIssue) {
        this.reassignIssue = reassignIssue;
        return this;
    }

    public GitLabProjectNotificationSettingsUpdatePayloadBuilder issueDue(final Boolean issueDue) {
        this.issueDue = issueDue;
        return this;
    }

    public GitLabProjectNotificationSettingsUpdatePayloadBuilder newMergeRequest(final Boolean newMergeRequest) {
        this.newMergeRequest = newMergeRequest;
        return this;
    }

    public GitLabProjectNotificationSettingsUpdatePayloadBuilder pushToMergeRequest(final Boolean pushToMergeRequest) {
        this.pushToMergeRequest = pushToMergeRequest;
        return this;
    }

    public GitLabProjectNotificationSettingsUpdatePayloadBuilder reopenMergeRequest(final Boolean reopenMergeRequest) {
        this.reopenMergeRequest = reopenMergeRequest;
        return this;
    }

    public GitLabProjectNotificationSettingsUpdatePayloadBuilder closeMergeRequest(final Boolean closeMergeRequest) {
        this.closeMergeRequest = closeMergeRequest;
        return this;
    }

    public GitLabProjectNotificationSettingsUpdatePayloadBuilder reassignMergeRequest(final Boolean reassignMergeRequest) {
        this.reassignMergeRequest = reassignMergeRequest;
        return this;
    }

    public GitLabProjectNotificationSettingsUpdatePayloadBuilder changeReviewerMergeRequest(final Boolean changeReviewerMergeRequest) {
        this.changeReviewerMergeRequest = changeReviewerMergeRequest;
        return this;
    }

    public GitLabProjectNotificationSettingsUpdatePayloadBuilder mergeMergeRequest(final Boolean mergeMergeRequest) {
        this.mergeMergeRequest = mergeMergeRequest;
        return this;
    }

    public GitLabProjectNotificationSettingsUpdatePayloadBuilder failedPipeline(final Boolean failedPipeline) {
        this.failedPipeline = failedPipeline;
        return this;
    }

    public GitLabProjectNotificationSettingsUpdatePayloadBuilder fixedPipeline(final Boolean fixedPipeline) {
        this.fixedPipeline = fixedPipeline;
        return this;
    }

    public GitLabProjectNotificationSettingsUpdatePayloadBuilder successPipeline(final Boolean successPipeline) {
        this.successPipeline = successPipeline;
        return this;
    }

    public GitLabProjectNotificationSettingsUpdatePayloadBuilder movedProject(final Boolean movedProject) {
        this.movedProject = movedProject;
        return this;
    }

    public GitLabProjectNotificationSettingsUpdatePayloadBuilder mergeWhenPipelineSucceeds(final Boolean mergeWhenPipelineSucceeds) {
        this.mergeWhenPipelineSucceeds = mergeWhenPipelineSucceeds;
        return this;
    }

    public GitLabProjectNotificationSettingsUpdatePayloadBuilder approver(final Boolean approver) {
        this.approver = approver;
        return this;
    }

    public GitLabProjectNotificationSettingsUpdatePayloadBuilder serviceAccountFailedPipeline(final Boolean serviceAccountFailedPipeline) {
        this.serviceAccountFailedPipeline = serviceAccountFailedPipeline;
        return this;
    }

    public GitLabProjectNotificationSettingsUpdatePayloadBuilder serviceAccountSuccessPipeline(final Boolean serviceAccountSuccessPipeline) {
        this.serviceAccountSuccessPipeline = serviceAccountSuccessPipeline;
        return this;
    }

    public GitLabProjectNotificationSettingsUpdatePayloadBuilder serviceAccountFixedPipeline(final Boolean serviceAccountFixedPipeline) {
        this.serviceAccountFixedPipeline = serviceAccountFixedPipeline;
        return this;
    }

    public GitLabProjectNotificationSettingsUpdatePayload build() {
        return new GitLabProjectNotificationSettingsUpdatePayload(level, newRelease, newNote, newIssue, reopenIssue, closeIssue, reassignIssue, issueDue, newMergeRequest, pushToMergeRequest, reopenMergeRequest, closeMergeRequest, reassignMergeRequest, changeReviewerMergeRequest, mergeMergeRequest, failedPipeline, fixedPipeline, successPipeline, movedProject, mergeWhenPipelineSucceeds, approver, serviceAccountFailedPipeline, serviceAccountSuccessPipeline, serviceAccountFixedPipeline);
    }
}
