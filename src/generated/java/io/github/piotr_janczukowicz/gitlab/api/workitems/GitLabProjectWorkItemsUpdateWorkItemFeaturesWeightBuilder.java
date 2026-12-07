package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsUpdateWorkItemFeaturesWeightBuilder {

    private Integer weight;

    private GitLabProjectWorkItemsUpdateWorkItemFeaturesWeightBuilder() {}

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesWeightBuilder builder() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesWeightBuilder();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesWeightBuilder builder(final GitLabProjectWorkItemsUpdateWorkItemFeaturesWeight from) {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesWeightBuilder()
                .weight(from.weight());
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesWeightBuilder weight(final Integer weight) {
        this.weight = weight;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesWeight build() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesWeight(weight);
    }
}
