package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsCreateWorkItemFeaturesWeightBuilder {

    private Integer weight;

    private GitLabGroupWorkItemsCreateWorkItemFeaturesWeightBuilder() {}

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesWeightBuilder builder() {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesWeightBuilder();
    }

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesWeightBuilder builder(final GitLabGroupWorkItemsCreateWorkItemFeaturesWeight from) {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesWeightBuilder()
                .weight(from.weight());
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesWeightBuilder weight(final Integer weight) {
        this.weight = weight;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesWeight build() {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesWeight(weight);
    }
}
