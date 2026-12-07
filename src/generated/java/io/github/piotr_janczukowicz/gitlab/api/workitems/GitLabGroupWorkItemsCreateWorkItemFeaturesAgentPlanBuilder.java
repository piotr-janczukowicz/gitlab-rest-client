package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsCreateWorkItemFeaturesAgentPlanBuilder {

    private String content;
    private Integer readinessScore;
    private String readinessScoreFeedback;

    private GitLabGroupWorkItemsCreateWorkItemFeaturesAgentPlanBuilder() {}

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesAgentPlanBuilder builder() {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesAgentPlanBuilder();
    }

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesAgentPlanBuilder builder(final GitLabGroupWorkItemsCreateWorkItemFeaturesAgentPlan from) {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesAgentPlanBuilder()
                .content(from.content())
                .readinessScore(from.readinessScore())
                .readinessScoreFeedback(from.readinessScoreFeedback());
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesAgentPlanBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesAgentPlanBuilder readinessScore(final Integer readinessScore) {
        this.readinessScore = readinessScore;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesAgentPlanBuilder readinessScoreFeedback(final String readinessScoreFeedback) {
        this.readinessScoreFeedback = readinessScoreFeedback;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesAgentPlan build() {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesAgentPlan(content, readinessScore, readinessScoreFeedback);
    }
}
