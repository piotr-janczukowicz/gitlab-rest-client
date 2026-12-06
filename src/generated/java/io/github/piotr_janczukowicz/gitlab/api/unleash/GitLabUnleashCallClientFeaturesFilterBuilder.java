package io.github.piotr_janczukowicz.gitlab.api.unleash;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUnleashCallClientFeaturesFilterBuilder {

    private String instanceId;
    private String appName;

    private GitLabUnleashCallClientFeaturesFilterBuilder() {}

    public static GitLabUnleashCallClientFeaturesFilterBuilder builder() {
        return new GitLabUnleashCallClientFeaturesFilterBuilder();
    }

    public static GitLabUnleashCallClientFeaturesFilterBuilder builder(final GitLabUnleashCallClientFeaturesFilter from) {
        return new GitLabUnleashCallClientFeaturesFilterBuilder()
                .instanceId(from.instanceId())
                .appName(from.appName());
    }

    public GitLabUnleashCallClientFeaturesFilterBuilder instanceId(final String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public GitLabUnleashCallClientFeaturesFilterBuilder appName(final String appName) {
        this.appName = appName;
        return this;
    }

    public GitLabUnleashCallClientFeaturesFilter build() {
        return new GitLabUnleashCallClientFeaturesFilter(instanceId, appName);
    }
}
