package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsPackagistPayloadBuilder {

    private String username;
    private String token;
    private String server;
    private Boolean pushEvents;
    private Boolean mergeRequestsEvents;
    private Boolean tagPushEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsPackagistPayloadBuilder() {}

    public static GitLabProjectIntegrationsPackagistPayloadBuilder builder() {
        return new GitLabProjectIntegrationsPackagistPayloadBuilder();
    }

    public static GitLabProjectIntegrationsPackagistPayloadBuilder builder(final GitLabProjectIntegrationsPackagistPayload from) {
        return new GitLabProjectIntegrationsPackagistPayloadBuilder()
                .username(from.username())
                .token(from.token())
                .server(from.server())
                .pushEvents(from.pushEvents())
                .mergeRequestsEvents(from.mergeRequestsEvents())
                .tagPushEvents(from.tagPushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsPackagistPayloadBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabProjectIntegrationsPackagistPayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabProjectIntegrationsPackagistPayloadBuilder server(final String server) {
        this.server = server;
        return this;
    }

    public GitLabProjectIntegrationsPackagistPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsPackagistPayloadBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabProjectIntegrationsPackagistPayloadBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabProjectIntegrationsPackagistPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsPackagistPayload build() {
        return new GitLabProjectIntegrationsPackagistPayload(username, token, server, pushEvents, mergeRequestsEvents, tagPushEvents, useInheritedSettings);
    }
}
