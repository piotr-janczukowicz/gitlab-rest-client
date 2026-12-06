package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsDroneCiServicePayloadBuilder {

    private Boolean enableSslVerification;
    private String droneUrl;
    private String token;
    private Boolean pushEvents;
    private Boolean mergeRequestsEvents;
    private Boolean tagPushEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsDroneCiServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsDroneCiServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsDroneCiServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsDroneCiServicePayloadBuilder builder(final GitLabProjectIntegrationsDroneCiServicePayload from) {
        return new GitLabProjectIntegrationsDroneCiServicePayloadBuilder()
                .enableSslVerification(from.enableSslVerification())
                .droneUrl(from.droneUrl())
                .token(from.token())
                .pushEvents(from.pushEvents())
                .mergeRequestsEvents(from.mergeRequestsEvents())
                .tagPushEvents(from.tagPushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsDroneCiServicePayloadBuilder enableSslVerification(final Boolean enableSslVerification) {
        this.enableSslVerification = enableSslVerification;
        return this;
    }

    public GitLabProjectIntegrationsDroneCiServicePayloadBuilder droneUrl(final String droneUrl) {
        this.droneUrl = droneUrl;
        return this;
    }

    public GitLabProjectIntegrationsDroneCiServicePayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabProjectIntegrationsDroneCiServicePayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsDroneCiServicePayloadBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabProjectIntegrationsDroneCiServicePayloadBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabProjectIntegrationsDroneCiServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsDroneCiServicePayload build() {
        return new GitLabProjectIntegrationsDroneCiServicePayload(enableSslVerification, droneUrl, token, pushEvents, mergeRequestsEvents, tagPushEvents, useInheritedSettings);
    }
}
