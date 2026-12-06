package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaBuilder {

    private String name;
    private GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaLevel level;
    private String reason;

    private GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaBuilder() {}

    public static GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaBuilder builder() {
        return new GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaBuilder();
    }

    public static GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaBuilder builder(final GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultArea from) {
        return new GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaBuilder()
                .name(from.name())
                .level(from.level())
                .reason(from.reason());
    }

    public GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaBuilder level(final GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaLevel level) {
        this.level = level;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaBuilder reason(final String reason) {
        this.reason = reason;
        return this;
    }

    public GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultArea build() {
        return new GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultArea(name, level, reason);
    }
}
