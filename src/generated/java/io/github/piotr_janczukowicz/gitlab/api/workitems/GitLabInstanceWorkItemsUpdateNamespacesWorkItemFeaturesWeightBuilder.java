package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesWeightBuilder {

    private Integer weight;

    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesWeightBuilder() {}

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesWeightBuilder builder() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesWeightBuilder();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesWeightBuilder builder(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesWeight from) {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesWeightBuilder()
                .weight(from.weight());
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesWeightBuilder weight(final Integer weight) {
        this.weight = weight;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesWeight build() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesWeight(weight);
    }
}
