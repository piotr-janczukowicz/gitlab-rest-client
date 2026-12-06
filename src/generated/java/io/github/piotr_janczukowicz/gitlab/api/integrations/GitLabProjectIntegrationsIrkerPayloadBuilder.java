package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsIrkerPayloadBuilder {

    private String serverHost;
    private Integer serverPort;
    private String defaultIrcUri;
    private String recipients;
    private Boolean colorizeMessages;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsIrkerPayloadBuilder() {}

    public static GitLabProjectIntegrationsIrkerPayloadBuilder builder() {
        return new GitLabProjectIntegrationsIrkerPayloadBuilder();
    }

    public static GitLabProjectIntegrationsIrkerPayloadBuilder builder(final GitLabProjectIntegrationsIrkerPayload from) {
        return new GitLabProjectIntegrationsIrkerPayloadBuilder()
                .serverHost(from.serverHost())
                .serverPort(from.serverPort())
                .defaultIrcUri(from.defaultIrcUri())
                .recipients(from.recipients())
                .colorizeMessages(from.colorizeMessages())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsIrkerPayloadBuilder serverHost(final String serverHost) {
        this.serverHost = serverHost;
        return this;
    }

    public GitLabProjectIntegrationsIrkerPayloadBuilder serverPort(final Integer serverPort) {
        this.serverPort = serverPort;
        return this;
    }

    public GitLabProjectIntegrationsIrkerPayloadBuilder defaultIrcUri(final String defaultIrcUri) {
        this.defaultIrcUri = defaultIrcUri;
        return this;
    }

    public GitLabProjectIntegrationsIrkerPayloadBuilder recipients(final String recipients) {
        this.recipients = recipients;
        return this;
    }

    public GitLabProjectIntegrationsIrkerPayloadBuilder colorizeMessages(final Boolean colorizeMessages) {
        this.colorizeMessages = colorizeMessages;
        return this;
    }

    public GitLabProjectIntegrationsIrkerPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsIrkerPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsIrkerPayload build() {
        return new GitLabProjectIntegrationsIrkerPayload(serverHost, serverPort, defaultIrcUri, recipients, colorizeMessages, pushEvents, useInheritedSettings);
    }
}
