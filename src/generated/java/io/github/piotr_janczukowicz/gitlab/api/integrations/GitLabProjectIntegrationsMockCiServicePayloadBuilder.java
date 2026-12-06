package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsMockCiServicePayloadBuilder {

    private Boolean enableSslVerification;
    private String mockServiceUrl;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsMockCiServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsMockCiServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsMockCiServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsMockCiServicePayloadBuilder builder(final GitLabProjectIntegrationsMockCiServicePayload from) {
        return new GitLabProjectIntegrationsMockCiServicePayloadBuilder()
                .enableSslVerification(from.enableSslVerification())
                .mockServiceUrl(from.mockServiceUrl())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsMockCiServicePayloadBuilder enableSslVerification(final Boolean enableSslVerification) {
        this.enableSslVerification = enableSslVerification;
        return this;
    }

    public GitLabProjectIntegrationsMockCiServicePayloadBuilder mockServiceUrl(final String mockServiceUrl) {
        this.mockServiceUrl = mockServiceUrl;
        return this;
    }

    public GitLabProjectIntegrationsMockCiServicePayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsMockCiServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsMockCiServicePayload build() {
        return new GitLabProjectIntegrationsMockCiServicePayload(enableSslVerification, mockServiceUrl, pushEvents, useInheritedSettings);
    }
}
