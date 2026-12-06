package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMergeRequest;

@Generated
public final class GitLabMergeRequestsStatusCheckResponseBuilder {

    private Long id;
    private GitLabMergeRequest mergeRequest;
    private GitLabMergeRequestsStatusCheckResponseExternalStatusCheck externalStatusCheck;

    private GitLabMergeRequestsStatusCheckResponseBuilder() {}

    public static GitLabMergeRequestsStatusCheckResponseBuilder builder() {
        return new GitLabMergeRequestsStatusCheckResponseBuilder();
    }

    public static GitLabMergeRequestsStatusCheckResponseBuilder builder(final GitLabMergeRequestsStatusCheckResponse from) {
        return new GitLabMergeRequestsStatusCheckResponseBuilder()
                .id(from.id())
                .mergeRequest(from.mergeRequest())
                .externalStatusCheck(from.externalStatusCheck());
    }

    public GitLabMergeRequestsStatusCheckResponseBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabMergeRequestsStatusCheckResponseBuilder mergeRequest(final GitLabMergeRequest mergeRequest) {
        this.mergeRequest = mergeRequest;
        return this;
    }

    public GitLabMergeRequestsStatusCheckResponseBuilder externalStatusCheck(final GitLabMergeRequestsStatusCheckResponseExternalStatusCheck externalStatusCheck) {
        this.externalStatusCheck = externalStatusCheck;
        return this;
    }

    public GitLabMergeRequestsStatusCheckResponse build() {
        return new GitLabMergeRequestsStatusCheckResponse(id, mergeRequest, externalStatusCheck);
    }
}
