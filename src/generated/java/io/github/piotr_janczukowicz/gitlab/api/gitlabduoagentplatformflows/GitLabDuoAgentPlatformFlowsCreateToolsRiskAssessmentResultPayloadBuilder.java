package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayloadBuilder {

    private String projectId;
    private long mergeRequestIid;
    private long workflowId;
    private String diffSha;
    private List<GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultArea> areas;

    private GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayloadBuilder() {}

    public static GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayloadBuilder builder() {
        return new GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayloadBuilder();
    }

    public static GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayloadBuilder builder(final GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayload from) {
        return new GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayloadBuilder()
                .projectId(from.projectId())
                .mergeRequestIid(from.mergeRequestIid())
                .workflowId(from.workflowId())
                .diffSha(from.diffSha())
                .areas(from.areas());
    }

    public GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayloadBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayloadBuilder mergeRequestIid(final long mergeRequestIid) {
        this.mergeRequestIid = mergeRequestIid;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayloadBuilder workflowId(final long workflowId) {
        this.workflowId = workflowId;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayloadBuilder diffSha(final String diffSha) {
        this.diffSha = diffSha;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayloadBuilder areas(final List<GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultArea> areas) {
        this.areas = areas;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayload build() {
        return new GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayload(projectId, mergeRequestIid, workflowId, diffSha, areas);
    }
}
