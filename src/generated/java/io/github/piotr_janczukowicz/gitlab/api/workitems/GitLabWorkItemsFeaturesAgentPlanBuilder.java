package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemsFeaturesAgentPlanBuilder {

    private Boolean aiPlanningEnabled;
    private Boolean hasContent;
    private Integer readinessScore;

    private GitLabWorkItemsFeaturesAgentPlanBuilder() {}

    public static GitLabWorkItemsFeaturesAgentPlanBuilder builder() {
        return new GitLabWorkItemsFeaturesAgentPlanBuilder();
    }

    public static GitLabWorkItemsFeaturesAgentPlanBuilder builder(final GitLabWorkItemsFeaturesAgentPlan from) {
        return new GitLabWorkItemsFeaturesAgentPlanBuilder()
                .aiPlanningEnabled(from.aiPlanningEnabled())
                .hasContent(from.hasContent())
                .readinessScore(from.readinessScore());
    }

    public GitLabWorkItemsFeaturesAgentPlanBuilder aiPlanningEnabled(final Boolean aiPlanningEnabled) {
        this.aiPlanningEnabled = aiPlanningEnabled;
        return this;
    }

    public GitLabWorkItemsFeaturesAgentPlanBuilder hasContent(final Boolean hasContent) {
        this.hasContent = hasContent;
        return this;
    }

    public GitLabWorkItemsFeaturesAgentPlanBuilder readinessScore(final Integer readinessScore) {
        this.readinessScore = readinessScore;
        return this;
    }

    public GitLabWorkItemsFeaturesAgentPlan build() {
        return new GitLabWorkItemsFeaturesAgentPlan(aiPlanningEnabled, hasContent, readinessScore);
    }
}
