package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsCreateWorkItemFeaturesIterationBuilder {

    private Long iterationId;

    private GitLabProjectWorkItemsCreateWorkItemFeaturesIterationBuilder() {}

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesIterationBuilder builder() {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesIterationBuilder();
    }

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesIterationBuilder builder(final GitLabProjectWorkItemsCreateWorkItemFeaturesIteration from) {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesIterationBuilder()
                .iterationId(from.iterationId());
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesIterationBuilder iterationId(final Long iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesIteration build() {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesIteration(iterationId);
    }
}
