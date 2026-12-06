package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIntegrationsMockCiPayloadBuilder {

    private Boolean enableSslVerification;
    private String mockServiceUrl;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabGroupIntegrationsMockCiPayloadBuilder() {}

    public static GitLabGroupIntegrationsMockCiPayloadBuilder builder() {
        return new GitLabGroupIntegrationsMockCiPayloadBuilder();
    }

    public static GitLabGroupIntegrationsMockCiPayloadBuilder builder(final GitLabGroupIntegrationsMockCiPayload from) {
        return new GitLabGroupIntegrationsMockCiPayloadBuilder()
                .enableSslVerification(from.enableSslVerification())
                .mockServiceUrl(from.mockServiceUrl())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabGroupIntegrationsMockCiPayloadBuilder enableSslVerification(final Boolean enableSslVerification) {
        this.enableSslVerification = enableSslVerification;
        return this;
    }

    public GitLabGroupIntegrationsMockCiPayloadBuilder mockServiceUrl(final String mockServiceUrl) {
        this.mockServiceUrl = mockServiceUrl;
        return this;
    }

    public GitLabGroupIntegrationsMockCiPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabGroupIntegrationsMockCiPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsMockCiPayload build() {
        return new GitLabGroupIntegrationsMockCiPayload(enableSslVerification, mockServiceUrl, pushEvents, useInheritedSettings);
    }
}
