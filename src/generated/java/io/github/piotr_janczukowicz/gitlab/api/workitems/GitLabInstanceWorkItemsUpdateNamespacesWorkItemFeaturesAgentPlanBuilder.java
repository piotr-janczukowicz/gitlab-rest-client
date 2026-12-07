package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAgentPlanBuilder {

    private String content;
    private Integer readinessScore;
    private String readinessScoreFeedback;

    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAgentPlanBuilder() {}

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAgentPlanBuilder builder() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAgentPlanBuilder();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAgentPlanBuilder builder(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAgentPlan from) {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAgentPlanBuilder()
                .content(from.content())
                .readinessScore(from.readinessScore())
                .readinessScoreFeedback(from.readinessScoreFeedback());
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAgentPlanBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAgentPlanBuilder readinessScore(final Integer readinessScore) {
        this.readinessScore = readinessScore;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAgentPlanBuilder readinessScoreFeedback(final String readinessScoreFeedback) {
        this.readinessScoreFeedback = readinessScoreFeedback;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAgentPlan build() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAgentPlan(content, readinessScore, readinessScoreFeedback);
    }
}
