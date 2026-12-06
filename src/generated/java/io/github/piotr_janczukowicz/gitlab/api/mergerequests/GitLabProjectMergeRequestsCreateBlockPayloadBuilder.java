package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectMergeRequestsCreateBlockPayloadBuilder {

    private Long blockingMergeRequestId;
    private Long blockingMergeRequestIid;
    private GitLabProjectMergeRequestsCreateBlockBlockingProjectId blockingProjectId;

    private GitLabProjectMergeRequestsCreateBlockPayloadBuilder() {}

    public static GitLabProjectMergeRequestsCreateBlockPayloadBuilder builder() {
        return new GitLabProjectMergeRequestsCreateBlockPayloadBuilder();
    }

    public static GitLabProjectMergeRequestsCreateBlockPayloadBuilder builder(final GitLabProjectMergeRequestsCreateBlockPayload from) {
        return new GitLabProjectMergeRequestsCreateBlockPayloadBuilder()
                .blockingMergeRequestId(from.blockingMergeRequestId())
                .blockingMergeRequestIid(from.blockingMergeRequestIid())
                .blockingProjectId(from.blockingProjectId());
    }

    public GitLabProjectMergeRequestsCreateBlockPayloadBuilder blockingMergeRequestId(final Long blockingMergeRequestId) {
        this.blockingMergeRequestId = blockingMergeRequestId;
        return this;
    }

    public GitLabProjectMergeRequestsCreateBlockPayloadBuilder blockingMergeRequestIid(final Long blockingMergeRequestIid) {
        this.blockingMergeRequestIid = blockingMergeRequestIid;
        return this;
    }

    public GitLabProjectMergeRequestsCreateBlockPayloadBuilder blockingProjectId(final GitLabProjectMergeRequestsCreateBlockBlockingProjectId blockingProjectId) {
        this.blockingProjectId = blockingProjectId;
        return this;
    }

    public GitLabProjectMergeRequestsCreateBlockPayload build() {
        return new GitLabProjectMergeRequestsCreateBlockPayload(blockingMergeRequestId, blockingMergeRequestIid, blockingProjectId);
    }
}
