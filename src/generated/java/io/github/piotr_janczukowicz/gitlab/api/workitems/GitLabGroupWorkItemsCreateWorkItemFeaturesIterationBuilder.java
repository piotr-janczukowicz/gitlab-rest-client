package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsCreateWorkItemFeaturesIterationBuilder {

    private Long iterationId;

    private GitLabGroupWorkItemsCreateWorkItemFeaturesIterationBuilder() {}

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesIterationBuilder builder() {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesIterationBuilder();
    }

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesIterationBuilder builder(final GitLabGroupWorkItemsCreateWorkItemFeaturesIteration from) {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesIterationBuilder()
                .iterationId(from.iterationId());
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesIterationBuilder iterationId(final Long iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesIteration build() {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesIteration(iterationId);
    }
}
