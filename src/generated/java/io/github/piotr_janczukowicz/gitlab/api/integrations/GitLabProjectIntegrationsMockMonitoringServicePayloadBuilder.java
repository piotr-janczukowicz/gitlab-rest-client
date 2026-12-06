package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsMockMonitoringServicePayloadBuilder {

    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsMockMonitoringServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsMockMonitoringServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsMockMonitoringServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsMockMonitoringServicePayloadBuilder builder(final GitLabProjectIntegrationsMockMonitoringServicePayload from) {
        return new GitLabProjectIntegrationsMockMonitoringServicePayloadBuilder()
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsMockMonitoringServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsMockMonitoringServicePayload build() {
        return new GitLabProjectIntegrationsMockMonitoringServicePayload(useInheritedSettings);
    }
}
