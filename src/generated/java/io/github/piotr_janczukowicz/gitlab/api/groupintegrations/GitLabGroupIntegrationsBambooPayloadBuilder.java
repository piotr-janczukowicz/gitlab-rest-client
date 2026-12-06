package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIntegrationsBambooPayloadBuilder {

    private Boolean enableSslVerification;
    private String bambooUrl;
    private String buildKey;
    private String username;
    private String password;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabGroupIntegrationsBambooPayloadBuilder() {}

    public static GitLabGroupIntegrationsBambooPayloadBuilder builder() {
        return new GitLabGroupIntegrationsBambooPayloadBuilder();
    }

    public static GitLabGroupIntegrationsBambooPayloadBuilder builder(final GitLabGroupIntegrationsBambooPayload from) {
        return new GitLabGroupIntegrationsBambooPayloadBuilder()
                .enableSslVerification(from.enableSslVerification())
                .bambooUrl(from.bambooUrl())
                .buildKey(from.buildKey())
                .username(from.username())
                .password(from.password())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabGroupIntegrationsBambooPayloadBuilder enableSslVerification(final Boolean enableSslVerification) {
        this.enableSslVerification = enableSslVerification;
        return this;
    }

    public GitLabGroupIntegrationsBambooPayloadBuilder bambooUrl(final String bambooUrl) {
        this.bambooUrl = bambooUrl;
        return this;
    }

    public GitLabGroupIntegrationsBambooPayloadBuilder buildKey(final String buildKey) {
        this.buildKey = buildKey;
        return this;
    }

    public GitLabGroupIntegrationsBambooPayloadBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabGroupIntegrationsBambooPayloadBuilder password(final String password) {
        this.password = password;
        return this;
    }

    public GitLabGroupIntegrationsBambooPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabGroupIntegrationsBambooPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsBambooPayload build() {
        return new GitLabGroupIntegrationsBambooPayload(enableSslVerification, bambooUrl, buildKey, username, password, pushEvents, useInheritedSettings);
    }
}
