package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIntegrationsPackagistPayloadBuilder {

    private String username;
    private String token;
    private String server;
    private Boolean pushEvents;
    private Boolean mergeRequestsEvents;
    private Boolean tagPushEvents;
    private Boolean useInheritedSettings;

    private GitLabGroupIntegrationsPackagistPayloadBuilder() {}

    public static GitLabGroupIntegrationsPackagistPayloadBuilder builder() {
        return new GitLabGroupIntegrationsPackagistPayloadBuilder();
    }

    public static GitLabGroupIntegrationsPackagistPayloadBuilder builder(final GitLabGroupIntegrationsPackagistPayload from) {
        return new GitLabGroupIntegrationsPackagistPayloadBuilder()
                .username(from.username())
                .token(from.token())
                .server(from.server())
                .pushEvents(from.pushEvents())
                .mergeRequestsEvents(from.mergeRequestsEvents())
                .tagPushEvents(from.tagPushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabGroupIntegrationsPackagistPayloadBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabGroupIntegrationsPackagistPayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabGroupIntegrationsPackagistPayloadBuilder server(final String server) {
        this.server = server;
        return this;
    }

    public GitLabGroupIntegrationsPackagistPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabGroupIntegrationsPackagistPayloadBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabGroupIntegrationsPackagistPayloadBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabGroupIntegrationsPackagistPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsPackagistPayload build() {
        return new GitLabGroupIntegrationsPackagistPayload(username, token, server, pushEvents, mergeRequestsEvents, tagPushEvents, useInheritedSettings);
    }
}
