package io.github.piotr_janczukowicz.gitlab.api.mergerequestapprovalsettings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestApprovalSettingBuilder {

    private Boolean allowAuthorApproval;
    private Boolean allowCommitterApproval;
    private Boolean allowOverridesToApproverListPerMergeRequest;
    private Boolean retainApprovalsOnPush;
    private Boolean selectiveCodeOwnerRemovals;
    private Boolean requirePasswordToApprove;
    private Boolean requireReauthenticationToApprove;

    private GitLabMergeRequestApprovalSettingBuilder() {}

    public static GitLabMergeRequestApprovalSettingBuilder builder() {
        return new GitLabMergeRequestApprovalSettingBuilder();
    }

    public static GitLabMergeRequestApprovalSettingBuilder builder(final GitLabMergeRequestApprovalSetting from) {
        return new GitLabMergeRequestApprovalSettingBuilder()
                .allowAuthorApproval(from.allowAuthorApproval())
                .allowCommitterApproval(from.allowCommitterApproval())
                .allowOverridesToApproverListPerMergeRequest(from.allowOverridesToApproverListPerMergeRequest())
                .retainApprovalsOnPush(from.retainApprovalsOnPush())
                .selectiveCodeOwnerRemovals(from.selectiveCodeOwnerRemovals())
                .requirePasswordToApprove(from.requirePasswordToApprove())
                .requireReauthenticationToApprove(from.requireReauthenticationToApprove());
    }

    public GitLabMergeRequestApprovalSettingBuilder allowAuthorApproval(final Boolean allowAuthorApproval) {
        this.allowAuthorApproval = allowAuthorApproval;
        return this;
    }

    public GitLabMergeRequestApprovalSettingBuilder allowCommitterApproval(final Boolean allowCommitterApproval) {
        this.allowCommitterApproval = allowCommitterApproval;
        return this;
    }

    public GitLabMergeRequestApprovalSettingBuilder allowOverridesToApproverListPerMergeRequest(final Boolean allowOverridesToApproverListPerMergeRequest) {
        this.allowOverridesToApproverListPerMergeRequest = allowOverridesToApproverListPerMergeRequest;
        return this;
    }

    public GitLabMergeRequestApprovalSettingBuilder retainApprovalsOnPush(final Boolean retainApprovalsOnPush) {
        this.retainApprovalsOnPush = retainApprovalsOnPush;
        return this;
    }

    public GitLabMergeRequestApprovalSettingBuilder selectiveCodeOwnerRemovals(final Boolean selectiveCodeOwnerRemovals) {
        this.selectiveCodeOwnerRemovals = selectiveCodeOwnerRemovals;
        return this;
    }

    public GitLabMergeRequestApprovalSettingBuilder requirePasswordToApprove(final Boolean requirePasswordToApprove) {
        this.requirePasswordToApprove = requirePasswordToApprove;
        return this;
    }

    public GitLabMergeRequestApprovalSettingBuilder requireReauthenticationToApprove(final Boolean requireReauthenticationToApprove) {
        this.requireReauthenticationToApprove = requireReauthenticationToApprove;
        return this;
    }

    public GitLabMergeRequestApprovalSetting build() {
        return new GitLabMergeRequestApprovalSetting(allowAuthorApproval, allowCommitterApproval, allowOverridesToApproverListPerMergeRequest, retainApprovalsOnPush, selectiveCodeOwnerRemovals, requirePasswordToApprove, requireReauthenticationToApprove);
    }
}
