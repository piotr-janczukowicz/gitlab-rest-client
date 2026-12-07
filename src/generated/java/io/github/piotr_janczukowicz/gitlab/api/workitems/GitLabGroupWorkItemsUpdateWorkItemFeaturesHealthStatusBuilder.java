package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsUpdateWorkItemFeaturesHealthStatusBuilder {

    private GitLabGroupWorkItemsUpdateWorkItemFeaturesHealthStatusHealthStatus healthStatus;

    private GitLabGroupWorkItemsUpdateWorkItemFeaturesHealthStatusBuilder() {}

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesHealthStatusBuilder builder() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesHealthStatusBuilder();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesHealthStatusBuilder builder(final GitLabGroupWorkItemsUpdateWorkItemFeaturesHealthStatus from) {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesHealthStatusBuilder()
                .healthStatus(from.healthStatus());
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesHealthStatusBuilder healthStatus(final GitLabGroupWorkItemsUpdateWorkItemFeaturesHealthStatusHealthStatus healthStatus) {
        this.healthStatus = healthStatus;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesHealthStatus build() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesHealthStatus(healthStatus);
    }
}
