package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesWeightBuilder {

    private Integer weight;

    private GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesWeightBuilder() {}

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesWeightBuilder builder() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesWeightBuilder();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesWeightBuilder builder(final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesWeight from) {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesWeightBuilder()
                .weight(from.weight());
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesWeightBuilder weight(final Integer weight) {
        this.weight = weight;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesWeight build() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesWeight(weight);
    }
}
