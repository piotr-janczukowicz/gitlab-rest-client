package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsMockMonitoringPayloadBuilder {

    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsMockMonitoringPayloadBuilder() {}

    public static GitLabProjectIntegrationsMockMonitoringPayloadBuilder builder() {
        return new GitLabProjectIntegrationsMockMonitoringPayloadBuilder();
    }

    public static GitLabProjectIntegrationsMockMonitoringPayloadBuilder builder(final GitLabProjectIntegrationsMockMonitoringPayload from) {
        return new GitLabProjectIntegrationsMockMonitoringPayloadBuilder()
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsMockMonitoringPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsMockMonitoringPayload build() {
        return new GitLabProjectIntegrationsMockMonitoringPayload(useInheritedSettings);
    }
}
