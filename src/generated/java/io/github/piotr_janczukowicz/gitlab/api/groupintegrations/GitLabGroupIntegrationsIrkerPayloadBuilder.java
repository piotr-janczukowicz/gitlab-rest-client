package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIntegrationsIrkerPayloadBuilder {

    private String serverHost;
    private Integer serverPort;
    private String defaultIrcUri;
    private String recipients;
    private Boolean colorizeMessages;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabGroupIntegrationsIrkerPayloadBuilder() {}

    public static GitLabGroupIntegrationsIrkerPayloadBuilder builder() {
        return new GitLabGroupIntegrationsIrkerPayloadBuilder();
    }

    public static GitLabGroupIntegrationsIrkerPayloadBuilder builder(final GitLabGroupIntegrationsIrkerPayload from) {
        return new GitLabGroupIntegrationsIrkerPayloadBuilder()
                .serverHost(from.serverHost())
                .serverPort(from.serverPort())
                .defaultIrcUri(from.defaultIrcUri())
                .recipients(from.recipients())
                .colorizeMessages(from.colorizeMessages())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabGroupIntegrationsIrkerPayloadBuilder serverHost(final String serverHost) {
        this.serverHost = serverHost;
        return this;
    }

    public GitLabGroupIntegrationsIrkerPayloadBuilder serverPort(final Integer serverPort) {
        this.serverPort = serverPort;
        return this;
    }

    public GitLabGroupIntegrationsIrkerPayloadBuilder defaultIrcUri(final String defaultIrcUri) {
        this.defaultIrcUri = defaultIrcUri;
        return this;
    }

    public GitLabGroupIntegrationsIrkerPayloadBuilder recipients(final String recipients) {
        this.recipients = recipients;
        return this;
    }

    public GitLabGroupIntegrationsIrkerPayloadBuilder colorizeMessages(final Boolean colorizeMessages) {
        this.colorizeMessages = colorizeMessages;
        return this;
    }

    public GitLabGroupIntegrationsIrkerPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabGroupIntegrationsIrkerPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsIrkerPayload build() {
        return new GitLabGroupIntegrationsIrkerPayload(serverHost, serverPort, defaultIrcUri, recipients, colorizeMessages, pushEvents, useInheritedSettings);
    }
}
