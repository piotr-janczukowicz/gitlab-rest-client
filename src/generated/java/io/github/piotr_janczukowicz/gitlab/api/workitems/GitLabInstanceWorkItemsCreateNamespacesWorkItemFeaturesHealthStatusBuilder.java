package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHealthStatusBuilder {

    private GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHealthStatusHealthStatus healthStatus;

    private GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHealthStatusBuilder() {}

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHealthStatusBuilder builder() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHealthStatusBuilder();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHealthStatusBuilder builder(final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHealthStatus from) {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHealthStatusBuilder()
                .healthStatus(from.healthStatus());
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHealthStatusBuilder healthStatus(final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHealthStatusHealthStatus healthStatus) {
        this.healthStatus = healthStatus;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHealthStatus build() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHealthStatus(healthStatus);
    }
}
