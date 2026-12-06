package io.github.piotr_janczukowicz.gitlab.api.unleash;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUnleashCallFeaturesFilterBuilder {

    private String instanceId;
    private String appName;

    private GitLabUnleashCallFeaturesFilterBuilder() {}

    public static GitLabUnleashCallFeaturesFilterBuilder builder() {
        return new GitLabUnleashCallFeaturesFilterBuilder();
    }

    public static GitLabUnleashCallFeaturesFilterBuilder builder(final GitLabUnleashCallFeaturesFilter from) {
        return new GitLabUnleashCallFeaturesFilterBuilder()
                .instanceId(from.instanceId())
                .appName(from.appName());
    }

    public GitLabUnleashCallFeaturesFilterBuilder instanceId(final String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public GitLabUnleashCallFeaturesFilterBuilder appName(final String appName) {
        this.appName = appName;
        return this;
    }

    public GitLabUnleashCallFeaturesFilter build() {
        return new GitLabUnleashCallFeaturesFilter(instanceId, appName);
    }
}
