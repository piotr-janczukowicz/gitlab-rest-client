package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectMergeRequestsApprovePayloadBuilder {

    private String sha;
    private Boolean publishReview;
    private String approvalPassword;

    private GitLabProjectMergeRequestsApprovePayloadBuilder() {}

    public static GitLabProjectMergeRequestsApprovePayloadBuilder builder() {
        return new GitLabProjectMergeRequestsApprovePayloadBuilder();
    }

    public static GitLabProjectMergeRequestsApprovePayloadBuilder builder(final GitLabProjectMergeRequestsApprovePayload from) {
        return new GitLabProjectMergeRequestsApprovePayloadBuilder()
                .sha(from.sha())
                .publishReview(from.publishReview())
                .approvalPassword(from.approvalPassword());
    }

    public GitLabProjectMergeRequestsApprovePayloadBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitLabProjectMergeRequestsApprovePayloadBuilder publishReview(final Boolean publishReview) {
        this.publishReview = publishReview;
        return this;
    }

    public GitLabProjectMergeRequestsApprovePayloadBuilder approvalPassword(final String approvalPassword) {
        this.approvalPassword = approvalPassword;
        return this;
    }

    public GitLabProjectMergeRequestsApprovePayload build() {
        return new GitLabProjectMergeRequestsApprovePayload(sha, publishReview, approvalPassword);
    }
}
