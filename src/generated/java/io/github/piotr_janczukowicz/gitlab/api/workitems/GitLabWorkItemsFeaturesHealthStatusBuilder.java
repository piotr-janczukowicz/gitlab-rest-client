package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemsFeaturesHealthStatusBuilder {

    private GitLabWorkItemsFeaturesHealthStatusHealthStatus healthStatus;

    private GitLabWorkItemsFeaturesHealthStatusBuilder() {}

    public static GitLabWorkItemsFeaturesHealthStatusBuilder builder() {
        return new GitLabWorkItemsFeaturesHealthStatusBuilder();
    }

    public static GitLabWorkItemsFeaturesHealthStatusBuilder builder(final GitLabWorkItemsFeaturesHealthStatus from) {
        return new GitLabWorkItemsFeaturesHealthStatusBuilder()
                .healthStatus(from.healthStatus());
    }

    public GitLabWorkItemsFeaturesHealthStatusBuilder healthStatus(final GitLabWorkItemsFeaturesHealthStatusHealthStatus healthStatus) {
        this.healthStatus = healthStatus;
        return this;
    }

    public GitLabWorkItemsFeaturesHealthStatus build() {
        return new GitLabWorkItemsFeaturesHealthStatus(healthStatus);
    }
}
