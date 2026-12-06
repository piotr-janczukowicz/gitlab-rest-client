package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsMockCiPayloadBuilder {

    private Boolean enableSslVerification;
    private String mockServiceUrl;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsMockCiPayloadBuilder() {}

    public static GitLabProjectIntegrationsMockCiPayloadBuilder builder() {
        return new GitLabProjectIntegrationsMockCiPayloadBuilder();
    }

    public static GitLabProjectIntegrationsMockCiPayloadBuilder builder(final GitLabProjectIntegrationsMockCiPayload from) {
        return new GitLabProjectIntegrationsMockCiPayloadBuilder()
                .enableSslVerification(from.enableSslVerification())
                .mockServiceUrl(from.mockServiceUrl())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsMockCiPayloadBuilder enableSslVerification(final Boolean enableSslVerification) {
        this.enableSslVerification = enableSslVerification;
        return this;
    }

    public GitLabProjectIntegrationsMockCiPayloadBuilder mockServiceUrl(final String mockServiceUrl) {
        this.mockServiceUrl = mockServiceUrl;
        return this;
    }

    public GitLabProjectIntegrationsMockCiPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsMockCiPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsMockCiPayload build() {
        return new GitLabProjectIntegrationsMockCiPayload(enableSslVerification, mockServiceUrl, pushEvents, useInheritedSettings);
    }
}
