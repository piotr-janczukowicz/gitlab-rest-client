package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsUpdateWorkItemFeaturesAgentPlanBuilder {

    private String content;
    private Integer readinessScore;
    private String readinessScoreFeedback;

    private GitLabGroupWorkItemsUpdateWorkItemFeaturesAgentPlanBuilder() {}

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesAgentPlanBuilder builder() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesAgentPlanBuilder();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesAgentPlanBuilder builder(final GitLabGroupWorkItemsUpdateWorkItemFeaturesAgentPlan from) {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesAgentPlanBuilder()
                .content(from.content())
                .readinessScore(from.readinessScore())
                .readinessScoreFeedback(from.readinessScoreFeedback());
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesAgentPlanBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesAgentPlanBuilder readinessScore(final Integer readinessScore) {
        this.readinessScore = readinessScore;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesAgentPlanBuilder readinessScoreFeedback(final String readinessScoreFeedback) {
        this.readinessScoreFeedback = readinessScoreFeedback;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesAgentPlan build() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesAgentPlan(content, readinessScore, readinessScoreFeedback);
    }
}
