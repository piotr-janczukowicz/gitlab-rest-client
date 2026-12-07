package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsCreateWorkItemFeaturesAgentPlanBuilder {

    private String content;
    private Integer readinessScore;
    private String readinessScoreFeedback;

    private GitLabProjectWorkItemsCreateWorkItemFeaturesAgentPlanBuilder() {}

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesAgentPlanBuilder builder() {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesAgentPlanBuilder();
    }

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesAgentPlanBuilder builder(final GitLabProjectWorkItemsCreateWorkItemFeaturesAgentPlan from) {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesAgentPlanBuilder()
                .content(from.content())
                .readinessScore(from.readinessScore())
                .readinessScoreFeedback(from.readinessScoreFeedback());
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesAgentPlanBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesAgentPlanBuilder readinessScore(final Integer readinessScore) {
        this.readinessScore = readinessScore;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesAgentPlanBuilder readinessScoreFeedback(final String readinessScoreFeedback) {
        this.readinessScoreFeedback = readinessScoreFeedback;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesAgentPlan build() {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesAgentPlan(content, readinessScore, readinessScoreFeedback);
    }
}
