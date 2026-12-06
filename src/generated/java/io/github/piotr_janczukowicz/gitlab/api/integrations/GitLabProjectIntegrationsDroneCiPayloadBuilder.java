package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsDroneCiPayloadBuilder {

    private Boolean enableSslVerification;
    private String droneUrl;
    private String token;
    private Boolean pushEvents;
    private Boolean mergeRequestsEvents;
    private Boolean tagPushEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsDroneCiPayloadBuilder() {}

    public static GitLabProjectIntegrationsDroneCiPayloadBuilder builder() {
        return new GitLabProjectIntegrationsDroneCiPayloadBuilder();
    }

    public static GitLabProjectIntegrationsDroneCiPayloadBuilder builder(final GitLabProjectIntegrationsDroneCiPayload from) {
        return new GitLabProjectIntegrationsDroneCiPayloadBuilder()
                .enableSslVerification(from.enableSslVerification())
                .droneUrl(from.droneUrl())
                .token(from.token())
                .pushEvents(from.pushEvents())
                .mergeRequestsEvents(from.mergeRequestsEvents())
                .tagPushEvents(from.tagPushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsDroneCiPayloadBuilder enableSslVerification(final Boolean enableSslVerification) {
        this.enableSslVerification = enableSslVerification;
        return this;
    }

    public GitLabProjectIntegrationsDroneCiPayloadBuilder droneUrl(final String droneUrl) {
        this.droneUrl = droneUrl;
        return this;
    }

    public GitLabProjectIntegrationsDroneCiPayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabProjectIntegrationsDroneCiPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsDroneCiPayloadBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabProjectIntegrationsDroneCiPayloadBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabProjectIntegrationsDroneCiPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsDroneCiPayload build() {
        return new GitLabProjectIntegrationsDroneCiPayload(enableSslVerification, droneUrl, token, pushEvents, mergeRequestsEvents, tagPushEvents, useInheritedSettings);
    }
}
