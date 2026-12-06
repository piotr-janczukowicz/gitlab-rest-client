package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIntegrationsMockMonitoringPayloadBuilder {

    private Boolean useInheritedSettings;

    private GitLabGroupIntegrationsMockMonitoringPayloadBuilder() {}

    public static GitLabGroupIntegrationsMockMonitoringPayloadBuilder builder() {
        return new GitLabGroupIntegrationsMockMonitoringPayloadBuilder();
    }

    public static GitLabGroupIntegrationsMockMonitoringPayloadBuilder builder(final GitLabGroupIntegrationsMockMonitoringPayload from) {
        return new GitLabGroupIntegrationsMockMonitoringPayloadBuilder()
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabGroupIntegrationsMockMonitoringPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsMockMonitoringPayload build() {
        return new GitLabGroupIntegrationsMockMonitoringPayload(useInheritedSettings);
    }
}
