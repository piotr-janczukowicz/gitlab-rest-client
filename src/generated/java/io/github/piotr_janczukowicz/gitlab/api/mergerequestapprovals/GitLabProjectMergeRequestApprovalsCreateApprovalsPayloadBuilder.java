package io.github.piotr_janczukowicz.gitlab.api.mergerequestapprovals;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectMergeRequestApprovalsCreateApprovalsPayloadBuilder {

    private Integer approvalsBeforeMerge;
    private Boolean resetApprovalsOnPush;
    private Boolean selectiveCodeOwnerRemovals;
    private Boolean disableOverridingApproversPerMergeRequest;
    private Boolean mergeRequestsAuthorApproval;
    private Boolean mergeRequestsDisableCommittersApproval;
    private Boolean requirePasswordToApprove;
    private Boolean requireReauthenticationToApprove;

    private GitLabProjectMergeRequestApprovalsCreateApprovalsPayloadBuilder() {}

    public static GitLabProjectMergeRequestApprovalsCreateApprovalsPayloadBuilder builder() {
        return new GitLabProjectMergeRequestApprovalsCreateApprovalsPayloadBuilder();
    }

    public static GitLabProjectMergeRequestApprovalsCreateApprovalsPayloadBuilder builder(final GitLabProjectMergeRequestApprovalsCreateApprovalsPayload from) {
        return new GitLabProjectMergeRequestApprovalsCreateApprovalsPayloadBuilder()
                .approvalsBeforeMerge(from.approvalsBeforeMerge())
                .resetApprovalsOnPush(from.resetApprovalsOnPush())
                .selectiveCodeOwnerRemovals(from.selectiveCodeOwnerRemovals())
                .disableOverridingApproversPerMergeRequest(from.disableOverridingApproversPerMergeRequest())
                .mergeRequestsAuthorApproval(from.mergeRequestsAuthorApproval())
                .mergeRequestsDisableCommittersApproval(from.mergeRequestsDisableCommittersApproval())
                .requirePasswordToApprove(from.requirePasswordToApprove())
                .requireReauthenticationToApprove(from.requireReauthenticationToApprove());
    }

    public GitLabProjectMergeRequestApprovalsCreateApprovalsPayloadBuilder approvalsBeforeMerge(final Integer approvalsBeforeMerge) {
        this.approvalsBeforeMerge = approvalsBeforeMerge;
        return this;
    }

    public GitLabProjectMergeRequestApprovalsCreateApprovalsPayloadBuilder resetApprovalsOnPush(final Boolean resetApprovalsOnPush) {
        this.resetApprovalsOnPush = resetApprovalsOnPush;
        return this;
    }

    public GitLabProjectMergeRequestApprovalsCreateApprovalsPayloadBuilder selectiveCodeOwnerRemovals(final Boolean selectiveCodeOwnerRemovals) {
        this.selectiveCodeOwnerRemovals = selectiveCodeOwnerRemovals;
        return this;
    }

    public GitLabProjectMergeRequestApprovalsCreateApprovalsPayloadBuilder disableOverridingApproversPerMergeRequest(final Boolean disableOverridingApproversPerMergeRequest) {
        this.disableOverridingApproversPerMergeRequest = disableOverridingApproversPerMergeRequest;
        return this;
    }

    public GitLabProjectMergeRequestApprovalsCreateApprovalsPayloadBuilder mergeRequestsAuthorApproval(final Boolean mergeRequestsAuthorApproval) {
        this.mergeRequestsAuthorApproval = mergeRequestsAuthorApproval;
        return this;
    }

    public GitLabProjectMergeRequestApprovalsCreateApprovalsPayloadBuilder mergeRequestsDisableCommittersApproval(final Boolean mergeRequestsDisableCommittersApproval) {
        this.mergeRequestsDisableCommittersApproval = mergeRequestsDisableCommittersApproval;
        return this;
    }

    public GitLabProjectMergeRequestApprovalsCreateApprovalsPayloadBuilder requirePasswordToApprove(final Boolean requirePasswordToApprove) {
        this.requirePasswordToApprove = requirePasswordToApprove;
        return this;
    }

    public GitLabProjectMergeRequestApprovalsCreateApprovalsPayloadBuilder requireReauthenticationToApprove(final Boolean requireReauthenticationToApprove) {
        this.requireReauthenticationToApprove = requireReauthenticationToApprove;
        return this;
    }

    public GitLabProjectMergeRequestApprovalsCreateApprovalsPayload build() {
        return new GitLabProjectMergeRequestApprovalsCreateApprovalsPayload(approvalsBeforeMerge, resetApprovalsOnPush, selectiveCodeOwnerRemovals, disableOverridingApproversPerMergeRequest, mergeRequestsAuthorApproval, mergeRequestsDisableCommittersApproval, requirePasswordToApprove, requireReauthenticationToApprove);
    }
}
