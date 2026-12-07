package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHealthStatusBuilder {

    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHealthStatusHealthStatus healthStatus;

    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHealthStatusBuilder() {}

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHealthStatusBuilder builder() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHealthStatusBuilder();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHealthStatusBuilder builder(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHealthStatus from) {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHealthStatusBuilder()
                .healthStatus(from.healthStatus());
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHealthStatusBuilder healthStatus(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHealthStatusHealthStatus healthStatus) {
        this.healthStatus = healthStatus;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHealthStatus build() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHealthStatus(healthStatus);
    }
}
