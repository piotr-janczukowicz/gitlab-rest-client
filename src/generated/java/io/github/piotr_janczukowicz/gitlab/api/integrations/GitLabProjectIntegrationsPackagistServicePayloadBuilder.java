package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsPackagistServicePayloadBuilder {

    private String username;
    private String token;
    private String server;
    private Boolean pushEvents;
    private Boolean mergeRequestsEvents;
    private Boolean tagPushEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsPackagistServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsPackagistServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsPackagistServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsPackagistServicePayloadBuilder builder(final GitLabProjectIntegrationsPackagistServicePayload from) {
        return new GitLabProjectIntegrationsPackagistServicePayloadBuilder()
                .username(from.username())
                .token(from.token())
                .server(from.server())
                .pushEvents(from.pushEvents())
                .mergeRequestsEvents(from.mergeRequestsEvents())
                .tagPushEvents(from.tagPushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsPackagistServicePayloadBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabProjectIntegrationsPackagistServicePayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabProjectIntegrationsPackagistServicePayloadBuilder server(final String server) {
        this.server = server;
        return this;
    }

    public GitLabProjectIntegrationsPackagistServicePayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsPackagistServicePayloadBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabProjectIntegrationsPackagistServicePayloadBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabProjectIntegrationsPackagistServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsPackagistServicePayload build() {
        return new GitLabProjectIntegrationsPackagistServicePayload(username, token, server, pushEvents, mergeRequestsEvents, tagPushEvents, useInheritedSettings);
    }
}
