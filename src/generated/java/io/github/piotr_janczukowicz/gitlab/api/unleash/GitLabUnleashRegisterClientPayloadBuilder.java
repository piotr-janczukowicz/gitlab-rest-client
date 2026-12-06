package io.github.piotr_janczukowicz.gitlab.api.unleash;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUnleashRegisterClientPayloadBuilder {

    private String instanceId;
    private String appName;

    private GitLabUnleashRegisterClientPayloadBuilder() {}

    public static GitLabUnleashRegisterClientPayloadBuilder builder() {
        return new GitLabUnleashRegisterClientPayloadBuilder();
    }

    public static GitLabUnleashRegisterClientPayloadBuilder builder(final GitLabUnleashRegisterClientPayload from) {
        return new GitLabUnleashRegisterClientPayloadBuilder()
                .instanceId(from.instanceId())
                .appName(from.appName());
    }

    public GitLabUnleashRegisterClientPayloadBuilder instanceId(final String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public GitLabUnleashRegisterClientPayloadBuilder appName(final String appName) {
        this.appName = appName;
        return this;
    }

    public GitLabUnleashRegisterClientPayload build() {
        return new GitLabUnleashRegisterClientPayload(instanceId, appName);
    }
}
