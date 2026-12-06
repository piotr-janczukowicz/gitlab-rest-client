package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsBambooServicePayloadBuilder {

    private Boolean enableSslVerification;
    private String bambooUrl;
    private String buildKey;
    private String username;
    private String password;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsBambooServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsBambooServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsBambooServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsBambooServicePayloadBuilder builder(final GitLabProjectIntegrationsBambooServicePayload from) {
        return new GitLabProjectIntegrationsBambooServicePayloadBuilder()
                .enableSslVerification(from.enableSslVerification())
                .bambooUrl(from.bambooUrl())
                .buildKey(from.buildKey())
                .username(from.username())
                .password(from.password())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsBambooServicePayloadBuilder enableSslVerification(final Boolean enableSslVerification) {
        this.enableSslVerification = enableSslVerification;
        return this;
    }

    public GitLabProjectIntegrationsBambooServicePayloadBuilder bambooUrl(final String bambooUrl) {
        this.bambooUrl = bambooUrl;
        return this;
    }

    public GitLabProjectIntegrationsBambooServicePayloadBuilder buildKey(final String buildKey) {
        this.buildKey = buildKey;
        return this;
    }

    public GitLabProjectIntegrationsBambooServicePayloadBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabProjectIntegrationsBambooServicePayloadBuilder password(final String password) {
        this.password = password;
        return this;
    }

    public GitLabProjectIntegrationsBambooServicePayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsBambooServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsBambooServicePayload build() {
        return new GitLabProjectIntegrationsBambooServicePayload(enableSslVerification, bambooUrl, buildKey, username, password, pushEvents, useInheritedSettings);
    }
}
