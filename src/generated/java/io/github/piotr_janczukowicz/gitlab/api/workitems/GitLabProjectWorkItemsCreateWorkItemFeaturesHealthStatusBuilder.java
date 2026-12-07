package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsCreateWorkItemFeaturesHealthStatusBuilder {

    private GitLabProjectWorkItemsCreateWorkItemFeaturesHealthStatusHealthStatus healthStatus;

    private GitLabProjectWorkItemsCreateWorkItemFeaturesHealthStatusBuilder() {}

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesHealthStatusBuilder builder() {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesHealthStatusBuilder();
    }

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesHealthStatusBuilder builder(final GitLabProjectWorkItemsCreateWorkItemFeaturesHealthStatus from) {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesHealthStatusBuilder()
                .healthStatus(from.healthStatus());
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesHealthStatusBuilder healthStatus(final GitLabProjectWorkItemsCreateWorkItemFeaturesHealthStatusHealthStatus healthStatus) {
        this.healthStatus = healthStatus;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesHealthStatus build() {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesHealthStatus(healthStatus);
    }
}
