package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsCreateWorkItemFeaturesWeightBuilder {

    private Integer weight;

    private GitLabProjectWorkItemsCreateWorkItemFeaturesWeightBuilder() {}

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesWeightBuilder builder() {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesWeightBuilder();
    }

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesWeightBuilder builder(final GitLabProjectWorkItemsCreateWorkItemFeaturesWeight from) {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesWeightBuilder()
                .weight(from.weight());
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesWeightBuilder weight(final Integer weight) {
        this.weight = weight;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesWeight build() {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesWeight(weight);
    }
}
