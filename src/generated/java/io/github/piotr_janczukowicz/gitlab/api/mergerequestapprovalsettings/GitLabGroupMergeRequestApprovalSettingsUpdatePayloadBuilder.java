package io.github.piotr_janczukowicz.gitlab.api.mergerequestapprovalsettings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupMergeRequestApprovalSettingsUpdatePayloadBuilder {

    private Boolean allowAuthorApproval;
    private Boolean allowCommitterApproval;
    private Boolean allowOverridesToApproverListPerMergeRequest;
    private Boolean retainApprovalsOnPush;
    private Boolean selectiveCodeOwnerRemovals;
    private Boolean requirePasswordToApprove;
    private Boolean requireReauthenticationToApprove;

    private GitLabGroupMergeRequestApprovalSettingsUpdatePayloadBuilder() {}

    public static GitLabGroupMergeRequestApprovalSettingsUpdatePayloadBuilder builder() {
        return new GitLabGroupMergeRequestApprovalSettingsUpdatePayloadBuilder();
    }

    public static GitLabGroupMergeRequestApprovalSettingsUpdatePayloadBuilder builder(final GitLabGroupMergeRequestApprovalSettingsUpdatePayload from) {
        return new GitLabGroupMergeRequestApprovalSettingsUpdatePayloadBuilder()
                .allowAuthorApproval(from.allowAuthorApproval())
                .allowCommitterApproval(from.allowCommitterApproval())
                .allowOverridesToApproverListPerMergeRequest(from.allowOverridesToApproverListPerMergeRequest())
                .retainApprovalsOnPush(from.retainApprovalsOnPush())
                .selectiveCodeOwnerRemovals(from.selectiveCodeOwnerRemovals())
                .requirePasswordToApprove(from.requirePasswordToApprove())
                .requireReauthenticationToApprove(from.requireReauthenticationToApprove());
    }

    public GitLabGroupMergeRequestApprovalSettingsUpdatePayloadBuilder allowAuthorApproval(final Boolean allowAuthorApproval) {
        this.allowAuthorApproval = allowAuthorApproval;
        return this;
    }

    public GitLabGroupMergeRequestApprovalSettingsUpdatePayloadBuilder allowCommitterApproval(final Boolean allowCommitterApproval) {
        this.allowCommitterApproval = allowCommitterApproval;
        return this;
    }

    public GitLabGroupMergeRequestApprovalSettingsUpdatePayloadBuilder allowOverridesToApproverListPerMergeRequest(final Boolean allowOverridesToApproverListPerMergeRequest) {
        this.allowOverridesToApproverListPerMergeRequest = allowOverridesToApproverListPerMergeRequest;
        return this;
    }

    public GitLabGroupMergeRequestApprovalSettingsUpdatePayloadBuilder retainApprovalsOnPush(final Boolean retainApprovalsOnPush) {
        this.retainApprovalsOnPush = retainApprovalsOnPush;
        return this;
    }

    public GitLabGroupMergeRequestApprovalSettingsUpdatePayloadBuilder selectiveCodeOwnerRemovals(final Boolean selectiveCodeOwnerRemovals) {
        this.selectiveCodeOwnerRemovals = selectiveCodeOwnerRemovals;
        return this;
    }

    public GitLabGroupMergeRequestApprovalSettingsUpdatePayloadBuilder requirePasswordToApprove(final Boolean requirePasswordToApprove) {
        this.requirePasswordToApprove = requirePasswordToApprove;
        return this;
    }

    public GitLabGroupMergeRequestApprovalSettingsUpdatePayloadBuilder requireReauthenticationToApprove(final Boolean requireReauthenticationToApprove) {
        this.requireReauthenticationToApprove = requireReauthenticationToApprove;
        return this;
    }

    public GitLabGroupMergeRequestApprovalSettingsUpdatePayload build() {
        return new GitLabGroupMergeRequestApprovalSettingsUpdatePayload(allowAuthorApproval, allowCommitterApproval, allowOverridesToApproverListPerMergeRequest, retainApprovalsOnPush, selectiveCodeOwnerRemovals, requirePasswordToApprove, requireReauthenticationToApprove);
    }
}
