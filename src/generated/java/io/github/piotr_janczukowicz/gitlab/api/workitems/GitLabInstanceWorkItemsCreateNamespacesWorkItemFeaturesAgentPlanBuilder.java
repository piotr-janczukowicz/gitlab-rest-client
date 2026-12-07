package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesAgentPlanBuilder {

    private String content;
    private Integer readinessScore;
    private String readinessScoreFeedback;

    private GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesAgentPlanBuilder() {}

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesAgentPlanBuilder builder() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesAgentPlanBuilder();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesAgentPlanBuilder builder(final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesAgentPlan from) {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesAgentPlanBuilder()
                .content(from.content())
                .readinessScore(from.readinessScore())
                .readinessScoreFeedback(from.readinessScoreFeedback());
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesAgentPlanBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesAgentPlanBuilder readinessScore(final Integer readinessScore) {
        this.readinessScore = readinessScore;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesAgentPlanBuilder readinessScoreFeedback(final String readinessScoreFeedback) {
        this.readinessScoreFeedback = readinessScoreFeedback;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesAgentPlan build() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesAgentPlan(content, readinessScore, readinessScoreFeedback);
    }
}
