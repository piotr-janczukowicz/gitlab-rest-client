package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesIterationBuilder {

    private Long iterationId;

    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesIterationBuilder() {}

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesIterationBuilder builder() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesIterationBuilder();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesIterationBuilder builder(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesIteration from) {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesIterationBuilder()
                .iterationId(from.iterationId());
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesIterationBuilder iterationId(final Long iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesIteration build() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesIteration(iterationId);
    }
}
