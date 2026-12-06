package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectMergeRequestsCreateStatusCheckResponsePayloadBuilder {

    private long externalStatusCheckId;
    private String sha;
    private GitLabProjectMergeRequestsCreateStatusCheckResponseStatus status;

    private GitLabProjectMergeRequestsCreateStatusCheckResponsePayloadBuilder() {}

    public static GitLabProjectMergeRequestsCreateStatusCheckResponsePayloadBuilder builder() {
        return new GitLabProjectMergeRequestsCreateStatusCheckResponsePayloadBuilder();
    }

    public static GitLabProjectMergeRequestsCreateStatusCheckResponsePayloadBuilder builder(final GitLabProjectMergeRequestsCreateStatusCheckResponsePayload from) {
        return new GitLabProjectMergeRequestsCreateStatusCheckResponsePayloadBuilder()
                .externalStatusCheckId(from.externalStatusCheckId())
                .sha(from.sha())
                .status(from.status());
    }

    public GitLabProjectMergeRequestsCreateStatusCheckResponsePayloadBuilder externalStatusCheckId(final long externalStatusCheckId) {
        this.externalStatusCheckId = externalStatusCheckId;
        return this;
    }

    public GitLabProjectMergeRequestsCreateStatusCheckResponsePayloadBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitLabProjectMergeRequestsCreateStatusCheckResponsePayloadBuilder status(final GitLabProjectMergeRequestsCreateStatusCheckResponseStatus status) {
        this.status = status;
        return this;
    }

    public GitLabProjectMergeRequestsCreateStatusCheckResponsePayload build() {
        return new GitLabProjectMergeRequestsCreateStatusCheckResponsePayload(externalStatusCheckId, sha, status);
    }
}
