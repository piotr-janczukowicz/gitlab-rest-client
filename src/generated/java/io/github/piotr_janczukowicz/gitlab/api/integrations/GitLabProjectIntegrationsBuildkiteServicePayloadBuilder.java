package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsBuildkiteServicePayloadBuilder {

    private String projectUrl;
    private String token;
    private Boolean enableSslVerification;
    private Boolean pushEvents;
    private Boolean mergeRequestsEvents;
    private Boolean tagPushEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsBuildkiteServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsBuildkiteServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsBuildkiteServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsBuildkiteServicePayloadBuilder builder(final GitLabProjectIntegrationsBuildkiteServicePayload from) {
        return new GitLabProjectIntegrationsBuildkiteServicePayloadBuilder()
                .projectUrl(from.projectUrl())
                .token(from.token())
                .enableSslVerification(from.enableSslVerification())
                .pushEvents(from.pushEvents())
                .mergeRequestsEvents(from.mergeRequestsEvents())
                .tagPushEvents(from.tagPushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsBuildkiteServicePayloadBuilder projectUrl(final String projectUrl) {
        this.projectUrl = projectUrl;
        return this;
    }

    public GitLabProjectIntegrationsBuildkiteServicePayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabProjectIntegrationsBuildkiteServicePayloadBuilder enableSslVerification(final Boolean enableSslVerification) {
        this.enableSslVerification = enableSslVerification;
        return this;
    }

    public GitLabProjectIntegrationsBuildkiteServicePayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsBuildkiteServicePayloadBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabProjectIntegrationsBuildkiteServicePayloadBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabProjectIntegrationsBuildkiteServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsBuildkiteServicePayload build() {
        return new GitLabProjectIntegrationsBuildkiteServicePayload(projectUrl, token, enableSslVerification, pushEvents, mergeRequestsEvents, tagPushEvents, useInheritedSettings);
    }
}
