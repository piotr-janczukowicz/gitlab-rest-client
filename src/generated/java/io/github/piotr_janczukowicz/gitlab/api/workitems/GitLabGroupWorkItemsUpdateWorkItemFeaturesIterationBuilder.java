package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsUpdateWorkItemFeaturesIterationBuilder {

    private Long iterationId;

    private GitLabGroupWorkItemsUpdateWorkItemFeaturesIterationBuilder() {}

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesIterationBuilder builder() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesIterationBuilder();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesIterationBuilder builder(final GitLabGroupWorkItemsUpdateWorkItemFeaturesIteration from) {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesIterationBuilder()
                .iterationId(from.iterationId());
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesIterationBuilder iterationId(final Long iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesIteration build() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesIteration(iterationId);
    }
}
