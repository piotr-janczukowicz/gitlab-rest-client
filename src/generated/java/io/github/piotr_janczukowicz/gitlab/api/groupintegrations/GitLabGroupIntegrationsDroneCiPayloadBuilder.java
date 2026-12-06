package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIntegrationsDroneCiPayloadBuilder {

    private Boolean enableSslVerification;
    private String droneUrl;
    private String token;
    private Boolean pushEvents;
    private Boolean mergeRequestsEvents;
    private Boolean tagPushEvents;
    private Boolean useInheritedSettings;

    private GitLabGroupIntegrationsDroneCiPayloadBuilder() {}

    public static GitLabGroupIntegrationsDroneCiPayloadBuilder builder() {
        return new GitLabGroupIntegrationsDroneCiPayloadBuilder();
    }

    public static GitLabGroupIntegrationsDroneCiPayloadBuilder builder(final GitLabGroupIntegrationsDroneCiPayload from) {
        return new GitLabGroupIntegrationsDroneCiPayloadBuilder()
                .enableSslVerification(from.enableSslVerification())
                .droneUrl(from.droneUrl())
                .token(from.token())
                .pushEvents(from.pushEvents())
                .mergeRequestsEvents(from.mergeRequestsEvents())
                .tagPushEvents(from.tagPushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabGroupIntegrationsDroneCiPayloadBuilder enableSslVerification(final Boolean enableSslVerification) {
        this.enableSslVerification = enableSslVerification;
        return this;
    }

    public GitLabGroupIntegrationsDroneCiPayloadBuilder droneUrl(final String droneUrl) {
        this.droneUrl = droneUrl;
        return this;
    }

    public GitLabGroupIntegrationsDroneCiPayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabGroupIntegrationsDroneCiPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabGroupIntegrationsDroneCiPayloadBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabGroupIntegrationsDroneCiPayloadBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabGroupIntegrationsDroneCiPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsDroneCiPayload build() {
        return new GitLabGroupIntegrationsDroneCiPayload(enableSslVerification, droneUrl, token, pushEvents, mergeRequestsEvents, tagPushEvents, useInheritedSettings);
    }
}
