package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemsFeaturesWeightBuilder {

    private Integer weight;
    private Integer rolledUpWeight;
    private Integer rolledUpCompletedWeight;

    private GitLabWorkItemsFeaturesWeightBuilder() {}

    public static GitLabWorkItemsFeaturesWeightBuilder builder() {
        return new GitLabWorkItemsFeaturesWeightBuilder();
    }

    public static GitLabWorkItemsFeaturesWeightBuilder builder(final GitLabWorkItemsFeaturesWeight from) {
        return new GitLabWorkItemsFeaturesWeightBuilder()
                .weight(from.weight())
                .rolledUpWeight(from.rolledUpWeight())
                .rolledUpCompletedWeight(from.rolledUpCompletedWeight());
    }

    public GitLabWorkItemsFeaturesWeightBuilder weight(final Integer weight) {
        this.weight = weight;
        return this;
    }

    public GitLabWorkItemsFeaturesWeightBuilder rolledUpWeight(final Integer rolledUpWeight) {
        this.rolledUpWeight = rolledUpWeight;
        return this;
    }

    public GitLabWorkItemsFeaturesWeightBuilder rolledUpCompletedWeight(final Integer rolledUpCompletedWeight) {
        this.rolledUpCompletedWeight = rolledUpCompletedWeight;
        return this;
    }

    public GitLabWorkItemsFeaturesWeight build() {
        return new GitLabWorkItemsFeaturesWeight(weight, rolledUpWeight, rolledUpCompletedWeight);
    }
}
