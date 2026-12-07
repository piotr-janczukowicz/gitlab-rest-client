package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsUpdateWorkItemFeaturesIterationBuilder {

    private Long iterationId;

    private GitLabProjectWorkItemsUpdateWorkItemFeaturesIterationBuilder() {}

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesIterationBuilder builder() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesIterationBuilder();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesIterationBuilder builder(final GitLabProjectWorkItemsUpdateWorkItemFeaturesIteration from) {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesIterationBuilder()
                .iterationId(from.iterationId());
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesIterationBuilder iterationId(final Long iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesIteration build() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesIteration(iterationId);
    }
}
