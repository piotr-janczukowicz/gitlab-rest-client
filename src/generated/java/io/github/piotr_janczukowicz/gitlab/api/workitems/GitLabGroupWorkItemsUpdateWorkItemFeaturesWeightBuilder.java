package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsUpdateWorkItemFeaturesWeightBuilder {

    private Integer weight;

    private GitLabGroupWorkItemsUpdateWorkItemFeaturesWeightBuilder() {}

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesWeightBuilder builder() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesWeightBuilder();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesWeightBuilder builder(final GitLabGroupWorkItemsUpdateWorkItemFeaturesWeight from) {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesWeightBuilder()
                .weight(from.weight());
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesWeightBuilder weight(final Integer weight) {
        this.weight = weight;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesWeight build() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesWeight(weight);
    }
}
