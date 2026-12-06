package io.github.piotr_janczukowicz.gitlab.api.mergerequestapprovals;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabApprovalSettingsBuilder {

    private List<GitLabApprover> approvers;
    private List<GitLabApproverGroup> approverGroups;
    private Integer approvalsBeforeMerge;
    private Boolean resetApprovalsOnPush;
    private Boolean selectiveCodeOwnerRemovals;
    private Boolean disableOverridingApproversPerMergeRequest;
    private Boolean mergeRequestsAuthorApproval;
    private Boolean mergeRequestsDisableCommittersApproval;
    private Boolean requirePasswordToApprove;
    private Boolean requireReauthenticationToApprove;

    private GitLabApprovalSettingsBuilder() {}

    public static GitLabApprovalSettingsBuilder builder() {
        return new GitLabApprovalSettingsBuilder();
    }

    public static GitLabApprovalSettingsBuilder builder(final GitLabApprovalSettings from) {
        return new GitLabApprovalSettingsBuilder()
                .approvers(from.approvers())
                .approverGroups(from.approverGroups())
                .approvalsBeforeMerge(from.approvalsBeforeMerge())
                .resetApprovalsOnPush(from.resetApprovalsOnPush())
                .selectiveCodeOwnerRemovals(from.selectiveCodeOwnerRemovals())
                .disableOverridingApproversPerMergeRequest(from.disableOverridingApproversPerMergeRequest())
                .mergeRequestsAuthorApproval(from.mergeRequestsAuthorApproval())
                .mergeRequestsDisableCommittersApproval(from.mergeRequestsDisableCommittersApproval())
                .requirePasswordToApprove(from.requirePasswordToApprove())
                .requireReauthenticationToApprove(from.requireReauthenticationToApprove());
    }

    public GitLabApprovalSettingsBuilder approvers(final List<GitLabApprover> approvers) {
        this.approvers = approvers;
        return this;
    }

    public GitLabApprovalSettingsBuilder approverGroups(final List<GitLabApproverGroup> approverGroups) {
        this.approverGroups = approverGroups;
        return this;
    }

    public GitLabApprovalSettingsBuilder approvalsBeforeMerge(final Integer approvalsBeforeMerge) {
        this.approvalsBeforeMerge = approvalsBeforeMerge;
        return this;
    }

    public GitLabApprovalSettingsBuilder resetApprovalsOnPush(final Boolean resetApprovalsOnPush) {
        this.resetApprovalsOnPush = resetApprovalsOnPush;
        return this;
    }

    public GitLabApprovalSettingsBuilder selectiveCodeOwnerRemovals(final Boolean selectiveCodeOwnerRemovals) {
        this.selectiveCodeOwnerRemovals = selectiveCodeOwnerRemovals;
        return this;
    }

    public GitLabApprovalSettingsBuilder disableOverridingApproversPerMergeRequest(final Boolean disableOverridingApproversPerMergeRequest) {
        this.disableOverridingApproversPerMergeRequest = disableOverridingApproversPerMergeRequest;
        return this;
    }

    public GitLabApprovalSettingsBuilder mergeRequestsAuthorApproval(final Boolean mergeRequestsAuthorApproval) {
        this.mergeRequestsAuthorApproval = mergeRequestsAuthorApproval;
        return this;
    }

    public GitLabApprovalSettingsBuilder mergeRequestsDisableCommittersApproval(final Boolean mergeRequestsDisableCommittersApproval) {
        this.mergeRequestsDisableCommittersApproval = mergeRequestsDisableCommittersApproval;
        return this;
    }

    public GitLabApprovalSettingsBuilder requirePasswordToApprove(final Boolean requirePasswordToApprove) {
        this.requirePasswordToApprove = requirePasswordToApprove;
        return this;
    }

    public GitLabApprovalSettingsBuilder requireReauthenticationToApprove(final Boolean requireReauthenticationToApprove) {
        this.requireReauthenticationToApprove = requireReauthenticationToApprove;
        return this;
    }

    public GitLabApprovalSettings build() {
        return new GitLabApprovalSettings(approvers, approverGroups, approvalsBeforeMerge, resetApprovalsOnPush, selectiveCodeOwnerRemovals, disableOverridingApproversPerMergeRequest, mergeRequestsAuthorApproval, mergeRequestsDisableCommittersApproval, requirePasswordToApprove, requireReauthenticationToApprove);
    }
}
