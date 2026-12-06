package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIntegrationsBuildkitePayloadBuilder {

    private String projectUrl;
    private String token;
    private Boolean enableSslVerification;
    private Boolean pushEvents;
    private Boolean mergeRequestsEvents;
    private Boolean tagPushEvents;
    private Boolean useInheritedSettings;

    private GitLabGroupIntegrationsBuildkitePayloadBuilder() {}

    public static GitLabGroupIntegrationsBuildkitePayloadBuilder builder() {
        return new GitLabGroupIntegrationsBuildkitePayloadBuilder();
    }

    public static GitLabGroupIntegrationsBuildkitePayloadBuilder builder(final GitLabGroupIntegrationsBuildkitePayload from) {
        return new GitLabGroupIntegrationsBuildkitePayloadBuilder()
                .projectUrl(from.projectUrl())
                .token(from.token())
                .enableSslVerification(from.enableSslVerification())
                .pushEvents(from.pushEvents())
                .mergeRequestsEvents(from.mergeRequestsEvents())
                .tagPushEvents(from.tagPushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabGroupIntegrationsBuildkitePayloadBuilder projectUrl(final String projectUrl) {
        this.projectUrl = projectUrl;
        return this;
    }

    public GitLabGroupIntegrationsBuildkitePayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabGroupIntegrationsBuildkitePayloadBuilder enableSslVerification(final Boolean enableSslVerification) {
        this.enableSslVerification = enableSslVerification;
        return this;
    }

    public GitLabGroupIntegrationsBuildkitePayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabGroupIntegrationsBuildkitePayloadBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabGroupIntegrationsBuildkitePayloadBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabGroupIntegrationsBuildkitePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsBuildkitePayload build() {
        return new GitLabGroupIntegrationsBuildkitePayload(projectUrl, token, enableSslVerification, pushEvents, mergeRequestsEvents, tagPushEvents, useInheritedSettings);
    }
}
