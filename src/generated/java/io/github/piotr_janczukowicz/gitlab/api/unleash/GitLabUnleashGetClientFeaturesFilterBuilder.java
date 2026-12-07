package io.github.piotr_janczukowicz.gitlab.api.unleash;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUnleashGetClientFeaturesFilterBuilder {

    private String instanceId;
    private String appName;

    private GitLabUnleashGetClientFeaturesFilterBuilder() {}

    public static GitLabUnleashGetClientFeaturesFilterBuilder builder() {
        return new GitLabUnleashGetClientFeaturesFilterBuilder();
    }

    public static GitLabUnleashGetClientFeaturesFilterBuilder builder(final GitLabUnleashGetClientFeaturesFilter from) {
        return new GitLabUnleashGetClientFeaturesFilterBuilder()
                .instanceId(from.instanceId())
                .appName(from.appName());
    }

    public GitLabUnleashGetClientFeaturesFilterBuilder instanceId(final String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public GitLabUnleashGetClientFeaturesFilterBuilder appName(final String appName) {
        this.appName = appName;
        return this;
    }

    public GitLabUnleashGetClientFeaturesFilter build() {
        return new GitLabUnleashGetClientFeaturesFilter(instanceId, appName);
    }
}
