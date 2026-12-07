package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsUpdateWorkItemFeaturesHealthStatusBuilder {

    private GitLabProjectWorkItemsUpdateWorkItemFeaturesHealthStatusHealthStatus healthStatus;

    private GitLabProjectWorkItemsUpdateWorkItemFeaturesHealthStatusBuilder() {}

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesHealthStatusBuilder builder() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesHealthStatusBuilder();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesHealthStatusBuilder builder(final GitLabProjectWorkItemsUpdateWorkItemFeaturesHealthStatus from) {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesHealthStatusBuilder()
                .healthStatus(from.healthStatus());
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesHealthStatusBuilder healthStatus(final GitLabProjectWorkItemsUpdateWorkItemFeaturesHealthStatusHealthStatus healthStatus) {
        this.healthStatus = healthStatus;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesHealthStatus build() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesHealthStatus(healthStatus);
    }
}
