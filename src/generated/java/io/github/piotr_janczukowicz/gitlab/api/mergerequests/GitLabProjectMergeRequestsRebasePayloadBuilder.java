package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectMergeRequestsRebasePayloadBuilder {

    private Boolean skipCi;

    private GitLabProjectMergeRequestsRebasePayloadBuilder() {}

    public static GitLabProjectMergeRequestsRebasePayloadBuilder builder() {
        return new GitLabProjectMergeRequestsRebasePayloadBuilder();
    }

    public static GitLabProjectMergeRequestsRebasePayloadBuilder builder(final GitLabProjectMergeRequestsRebasePayload from) {
        return new GitLabProjectMergeRequestsRebasePayloadBuilder()
                .skipCi(from.skipCi());
    }

    public GitLabProjectMergeRequestsRebasePayloadBuilder skipCi(final Boolean skipCi) {
        this.skipCi = skipCi;
        return this;
    }

    public GitLabProjectMergeRequestsRebasePayload build() {
        return new GitLabProjectMergeRequestsRebasePayload(skipCi);
    }
}
