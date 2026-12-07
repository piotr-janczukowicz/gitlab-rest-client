package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsCreateWorkItemFeaturesHealthStatusBuilder {

    private GitLabGroupWorkItemsCreateWorkItemFeaturesHealthStatusHealthStatus healthStatus;

    private GitLabGroupWorkItemsCreateWorkItemFeaturesHealthStatusBuilder() {}

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesHealthStatusBuilder builder() {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesHealthStatusBuilder();
    }

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesHealthStatusBuilder builder(final GitLabGroupWorkItemsCreateWorkItemFeaturesHealthStatus from) {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesHealthStatusBuilder()
                .healthStatus(from.healthStatus());
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesHealthStatusBuilder healthStatus(final GitLabGroupWorkItemsCreateWorkItemFeaturesHealthStatusHealthStatus healthStatus) {
        this.healthStatus = healthStatus;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesHealthStatus build() {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesHealthStatus(healthStatus);
    }
}
