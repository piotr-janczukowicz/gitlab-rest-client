package io.github.piotr_janczukowicz.gitlab.api.unleash;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUnleashCreateClientMetricPayloadBuilder {

    private String instanceId;
    private String appName;

    private GitLabUnleashCreateClientMetricPayloadBuilder() {}

    public static GitLabUnleashCreateClientMetricPayloadBuilder builder() {
        return new GitLabUnleashCreateClientMetricPayloadBuilder();
    }

    public static GitLabUnleashCreateClientMetricPayloadBuilder builder(final GitLabUnleashCreateClientMetricPayload from) {
        return new GitLabUnleashCreateClientMetricPayloadBuilder()
                .instanceId(from.instanceId())
                .appName(from.appName());
    }

    public GitLabUnleashCreateClientMetricPayloadBuilder instanceId(final String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public GitLabUnleashCreateClientMetricPayloadBuilder appName(final String appName) {
        this.appName = appName;
        return this;
    }

    public GitLabUnleashCreateClientMetricPayload build() {
        return new GitLabUnleashCreateClientMetricPayload(instanceId, appName);
    }
}
