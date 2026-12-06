package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsIrkerServicePayloadBuilder {

    private String serverHost;
    private Integer serverPort;
    private String defaultIrcUri;
    private String recipients;
    private Boolean colorizeMessages;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsIrkerServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsIrkerServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsIrkerServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsIrkerServicePayloadBuilder builder(final GitLabProjectIntegrationsIrkerServicePayload from) {
        return new GitLabProjectIntegrationsIrkerServicePayloadBuilder()
                .serverHost(from.serverHost())
                .serverPort(from.serverPort())
                .defaultIrcUri(from.defaultIrcUri())
                .recipients(from.recipients())
                .colorizeMessages(from.colorizeMessages())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsIrkerServicePayloadBuilder serverHost(final String serverHost) {
        this.serverHost = serverHost;
        return this;
    }

    public GitLabProjectIntegrationsIrkerServicePayloadBuilder serverPort(final Integer serverPort) {
        this.serverPort = serverPort;
        return this;
    }

    public GitLabProjectIntegrationsIrkerServicePayloadBuilder defaultIrcUri(final String defaultIrcUri) {
        this.defaultIrcUri = defaultIrcUri;
        return this;
    }

    public GitLabProjectIntegrationsIrkerServicePayloadBuilder recipients(final String recipients) {
        this.recipients = recipients;
        return this;
    }

    public GitLabProjectIntegrationsIrkerServicePayloadBuilder colorizeMessages(final Boolean colorizeMessages) {
        this.colorizeMessages = colorizeMessages;
        return this;
    }

    public GitLabProjectIntegrationsIrkerServicePayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsIrkerServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsIrkerServicePayload build() {
        return new GitLabProjectIntegrationsIrkerServicePayload(serverHost, serverPort, defaultIrcUri, recipients, colorizeMessages, pushEvents, useInheritedSettings);
    }
}
