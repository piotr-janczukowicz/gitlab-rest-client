package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsUpdateWorkItemFeaturesAgentPlanBuilder {

    private String content;
    private Integer readinessScore;
    private String readinessScoreFeedback;

    private GitLabProjectWorkItemsUpdateWorkItemFeaturesAgentPlanBuilder() {}

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesAgentPlanBuilder builder() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesAgentPlanBuilder();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesAgentPlanBuilder builder(final GitLabProjectWorkItemsUpdateWorkItemFeaturesAgentPlan from) {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesAgentPlanBuilder()
                .content(from.content())
                .readinessScore(from.readinessScore())
                .readinessScoreFeedback(from.readinessScoreFeedback());
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesAgentPlanBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesAgentPlanBuilder readinessScore(final Integer readinessScore) {
        this.readinessScore = readinessScore;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesAgentPlanBuilder readinessScoreFeedback(final String readinessScoreFeedback) {
        this.readinessScoreFeedback = readinessScoreFeedback;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesAgentPlan build() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesAgentPlan(content, readinessScore, readinessScoreFeedback);
    }
}
