package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoAgentPlatformFlowsCallCodeReviewCustomInstructionsFilterBuilder {

    private String projectId;
    private long mergeRequestIid;

    private GitLabDuoAgentPlatformFlowsCallCodeReviewCustomInstructionsFilterBuilder() {}

    public static GitLabDuoAgentPlatformFlowsCallCodeReviewCustomInstructionsFilterBuilder builder() {
        return new GitLabDuoAgentPlatformFlowsCallCodeReviewCustomInstructionsFilterBuilder();
    }

    public static GitLabDuoAgentPlatformFlowsCallCodeReviewCustomInstructionsFilterBuilder builder(final GitLabDuoAgentPlatformFlowsCallCodeReviewCustomInstructionsFilter from) {
        return new GitLabDuoAgentPlatformFlowsCallCodeReviewCustomInstructionsFilterBuilder()
                .projectId(from.projectId())
                .mergeRequestIid(from.mergeRequestIid());
    }

    public GitLabDuoAgentPlatformFlowsCallCodeReviewCustomInstructionsFilterBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCallCodeReviewCustomInstructionsFilterBuilder mergeRequestIid(final long mergeRequestIid) {
        this.mergeRequestIid = mergeRequestIid;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCallCodeReviewCustomInstructionsFilter build() {
        return new GitLabDuoAgentPlatformFlowsCallCodeReviewCustomInstructionsFilter(projectId, mergeRequestIid);
    }
}
