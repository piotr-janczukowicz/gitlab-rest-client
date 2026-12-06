package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectMergeRequestsCreatePipelinePayloadBuilder {

    private Boolean async;

    private GitLabProjectMergeRequestsCreatePipelinePayloadBuilder() {}

    public static GitLabProjectMergeRequestsCreatePipelinePayloadBuilder builder() {
        return new GitLabProjectMergeRequestsCreatePipelinePayloadBuilder();
    }

    public static GitLabProjectMergeRequestsCreatePipelinePayloadBuilder builder(final GitLabProjectMergeRequestsCreatePipelinePayload from) {
        return new GitLabProjectMergeRequestsCreatePipelinePayloadBuilder()
                .async(from.async());
    }

    public GitLabProjectMergeRequestsCreatePipelinePayloadBuilder async(final Boolean async) {
        this.async = async;
        return this;
    }

    public GitLabProjectMergeRequestsCreatePipelinePayload build() {
        return new GitLabProjectMergeRequestsCreatePipelinePayload(async);
    }
}
