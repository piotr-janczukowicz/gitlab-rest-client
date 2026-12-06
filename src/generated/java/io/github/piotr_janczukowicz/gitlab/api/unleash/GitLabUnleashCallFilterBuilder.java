package io.github.piotr_janczukowicz.gitlab.api.unleash;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUnleashCallFilterBuilder {

    private String instanceId;
    private String appName;

    private GitLabUnleashCallFilterBuilder() {}

    public static GitLabUnleashCallFilterBuilder builder() {
        return new GitLabUnleashCallFilterBuilder();
    }

    public static GitLabUnleashCallFilterBuilder builder(final GitLabUnleashCallFilter from) {
        return new GitLabUnleashCallFilterBuilder()
                .instanceId(from.instanceId())
                .appName(from.appName());
    }

    public GitLabUnleashCallFilterBuilder instanceId(final String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public GitLabUnleashCallFilterBuilder appName(final String appName) {
        this.appName = appName;
        return this;
    }

    public GitLabUnleashCallFilter build() {
        return new GitLabUnleashCallFilter(instanceId, appName);
    }
}
