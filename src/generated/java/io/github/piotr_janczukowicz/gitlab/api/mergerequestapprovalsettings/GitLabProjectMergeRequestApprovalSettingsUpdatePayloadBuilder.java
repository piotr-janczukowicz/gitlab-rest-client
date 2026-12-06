package io.github.piotr_janczukowicz.gitlab.api.mergerequestapprovalsettings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectMergeRequestApprovalSettingsUpdatePayloadBuilder {

    private Boolean allowAuthorApproval;
    private Boolean allowCommitterApproval;
    private Boolean allowOverridesToApproverListPerMergeRequest;
    private Boolean retainApprovalsOnPush;
    private Boolean selectiveCodeOwnerRemovals;
    private Boolean requirePasswordToApprove;
    private Boolean requireReauthenticationToApprove;

    private GitLabProjectMergeRequestApprovalSettingsUpdatePayloadBuilder() {}

    public static GitLabProjectMergeRequestApprovalSettingsUpdatePayloadBuilder builder() {
        return new GitLabProjectMergeRequestApprovalSettingsUpdatePayloadBuilder();
    }

    public static GitLabProjectMergeRequestApprovalSettingsUpdatePayloadBuilder builder(final GitLabProjectMergeRequestApprovalSettingsUpdatePayload from) {
        return new GitLabProjectMergeRequestApprovalSettingsUpdatePayloadBuilder()
                .allowAuthorApproval(from.allowAuthorApproval())
                .allowCommitterApproval(from.allowCommitterApproval())
                .allowOverridesToApproverListPerMergeRequest(from.allowOverridesToApproverListPerMergeRequest())
                .retainApprovalsOnPush(from.retainApprovalsOnPush())
                .selectiveCodeOwnerRemovals(from.selectiveCodeOwnerRemovals())
                .requirePasswordToApprove(from.requirePasswordToApprove())
                .requireReauthenticationToApprove(from.requireReauthenticationToApprove());
    }

    public GitLabProjectMergeRequestApprovalSettingsUpdatePayloadBuilder allowAuthorApproval(final Boolean allowAuthorApproval) {
        this.allowAuthorApproval = allowAuthorApproval;
        return this;
    }

    public GitLabProjectMergeRequestApprovalSettingsUpdatePayloadBuilder allowCommitterApproval(final Boolean allowCommitterApproval) {
        this.allowCommitterApproval = allowCommitterApproval;
        return this;
    }

    public GitLabProjectMergeRequestApprovalSettingsUpdatePayloadBuilder allowOverridesToApproverListPerMergeRequest(final Boolean allowOverridesToApproverListPerMergeRequest) {
        this.allowOverridesToApproverListPerMergeRequest = allowOverridesToApproverListPerMergeRequest;
        return this;
    }

    public GitLabProjectMergeRequestApprovalSettingsUpdatePayloadBuilder retainApprovalsOnPush(final Boolean retainApprovalsOnPush) {
        this.retainApprovalsOnPush = retainApprovalsOnPush;
        return this;
    }

    public GitLabProjectMergeRequestApprovalSettingsUpdatePayloadBuilder selectiveCodeOwnerRemovals(final Boolean selectiveCodeOwnerRemovals) {
        this.selectiveCodeOwnerRemovals = selectiveCodeOwnerRemovals;
        return this;
    }

    public GitLabProjectMergeRequestApprovalSettingsUpdatePayloadBuilder requirePasswordToApprove(final Boolean requirePasswordToApprove) {
        this.requirePasswordToApprove = requirePasswordToApprove;
        return this;
    }

    public GitLabProjectMergeRequestApprovalSettingsUpdatePayloadBuilder requireReauthenticationToApprove(final Boolean requireReauthenticationToApprove) {
        this.requireReauthenticationToApprove = requireReauthenticationToApprove;
        return this;
    }

    public GitLabProjectMergeRequestApprovalSettingsUpdatePayload build() {
        return new GitLabProjectMergeRequestApprovalSettingsUpdatePayload(allowAuthorApproval, allowCommitterApproval, allowOverridesToApproverListPerMergeRequest, retainApprovalsOnPush, selectiveCodeOwnerRemovals, requirePasswordToApprove, requireReauthenticationToApprove);
    }
}
