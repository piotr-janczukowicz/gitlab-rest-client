package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesIterationBuilder {

    private Long iterationId;

    private GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesIterationBuilder() {}

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesIterationBuilder builder() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesIterationBuilder();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesIterationBuilder builder(final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesIteration from) {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesIterationBuilder()
                .iterationId(from.iterationId());
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesIterationBuilder iterationId(final Long iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesIteration build() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesIteration(iterationId);
    }
}
