package io.github.piotr_janczukowicz.gitlab.api.unleash;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUnleashGetFeaturesFilterBuilder {

    private String instanceId;
    private String appName;

    private GitLabUnleashGetFeaturesFilterBuilder() {}

    public static GitLabUnleashGetFeaturesFilterBuilder builder() {
        return new GitLabUnleashGetFeaturesFilterBuilder();
    }

    public static GitLabUnleashGetFeaturesFilterBuilder builder(final GitLabUnleashGetFeaturesFilter from) {
        return new GitLabUnleashGetFeaturesFilterBuilder()
                .instanceId(from.instanceId())
                .appName(from.appName());
    }

    public GitLabUnleashGetFeaturesFilterBuilder instanceId(final String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public GitLabUnleashGetFeaturesFilterBuilder appName(final String appName) {
        this.appName = appName;
        return this;
    }

    public GitLabUnleashGetFeaturesFilter build() {
        return new GitLabUnleashGetFeaturesFilter(instanceId, appName);
    }
}
