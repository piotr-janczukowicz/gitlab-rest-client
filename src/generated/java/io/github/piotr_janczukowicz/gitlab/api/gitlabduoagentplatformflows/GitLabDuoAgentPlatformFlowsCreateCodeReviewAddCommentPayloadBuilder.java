package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoAgentPlatformFlowsCreateCodeReviewAddCommentPayloadBuilder {

    private String projectId;
    private long mergeRequestIid;
    private String reviewOutput;
    private Long workflowId;

    private GitLabDuoAgentPlatformFlowsCreateCodeReviewAddCommentPayloadBuilder() {}

    public static GitLabDuoAgentPlatformFlowsCreateCodeReviewAddCommentPayloadBuilder builder() {
        return new GitLabDuoAgentPlatformFlowsCreateCodeReviewAddCommentPayloadBuilder();
    }

    public static GitLabDuoAgentPlatformFlowsCreateCodeReviewAddCommentPayloadBuilder builder(final GitLabDuoAgentPlatformFlowsCreateCodeReviewAddCommentPayload from) {
        return new GitLabDuoAgentPlatformFlowsCreateCodeReviewAddCommentPayloadBuilder()
                .projectId(from.projectId())
                .mergeRequestIid(from.mergeRequestIid())
                .reviewOutput(from.reviewOutput())
                .workflowId(from.workflowId());
    }

    public GitLabDuoAgentPlatformFlowsCreateCodeReviewAddCommentPayloadBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateCodeReviewAddCommentPayloadBuilder mergeRequestIid(final long mergeRequestIid) {
        this.mergeRequestIid = mergeRequestIid;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateCodeReviewAddCommentPayloadBuilder reviewOutput(final String reviewOutput) {
        this.reviewOutput = reviewOutput;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateCodeReviewAddCommentPayloadBuilder workflowId(final Long workflowId) {
        this.workflowId = workflowId;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateCodeReviewAddCommentPayload build() {
        return new GitLabDuoAgentPlatformFlowsCreateCodeReviewAddCommentPayload(projectId, mergeRequestIid, reviewOutput, workflowId);
    }
}
