package io.github.piotr_janczukowicz.gitlab.api.mergerequestapprovals;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectMergeRequestApprovalsCreateRequestsApprovalsPayloadBuilder {

    private int approvalsRequired;

    private GitLabProjectMergeRequestApprovalsCreateRequestsApprovalsPayloadBuilder() {}

    public static GitLabProjectMergeRequestApprovalsCreateRequestsApprovalsPayloadBuilder builder() {
        return new GitLabProjectMergeRequestApprovalsCreateRequestsApprovalsPayloadBuilder();
    }

    public static GitLabProjectMergeRequestApprovalsCreateRequestsApprovalsPayloadBuilder builder(final GitLabProjectMergeRequestApprovalsCreateRequestsApprovalsPayload from) {
        return new GitLabProjectMergeRequestApprovalsCreateRequestsApprovalsPayloadBuilder()
                .approvalsRequired(from.approvalsRequired());
    }

    public GitLabProjectMergeRequestApprovalsCreateRequestsApprovalsPayloadBuilder approvalsRequired(final int approvalsRequired) {
        this.approvalsRequired = approvalsRequired;
        return this;
    }

    public GitLabProjectMergeRequestApprovalsCreateRequestsApprovalsPayload build() {
        return new GitLabProjectMergeRequestApprovalsCreateRequestsApprovalsPayload(approvalsRequired);
    }
}
