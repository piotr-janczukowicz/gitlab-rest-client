package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsBuildkitePayloadBuilder {

    private String projectUrl;
    private String token;
    private Boolean enableSslVerification;
    private Boolean pushEvents;
    private Boolean mergeRequestsEvents;
    private Boolean tagPushEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsBuildkitePayloadBuilder() {}

    public static GitLabProjectIntegrationsBuildkitePayloadBuilder builder() {
        return new GitLabProjectIntegrationsBuildkitePayloadBuilder();
    }

    public static GitLabProjectIntegrationsBuildkitePayloadBuilder builder(final GitLabProjectIntegrationsBuildkitePayload from) {
        return new GitLabProjectIntegrationsBuildkitePayloadBuilder()
                .projectUrl(from.projectUrl())
                .token(from.token())
                .enableSslVerification(from.enableSslVerification())
                .pushEvents(from.pushEvents())
                .mergeRequestsEvents(from.mergeRequestsEvents())
                .tagPushEvents(from.tagPushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsBuildkitePayloadBuilder projectUrl(final String projectUrl) {
        this.projectUrl = projectUrl;
        return this;
    }

    public GitLabProjectIntegrationsBuildkitePayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabProjectIntegrationsBuildkitePayloadBuilder enableSslVerification(final Boolean enableSslVerification) {
        this.enableSslVerification = enableSslVerification;
        return this;
    }

    public GitLabProjectIntegrationsBuildkitePayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsBuildkitePayloadBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabProjectIntegrationsBuildkitePayloadBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabProjectIntegrationsBuildkitePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsBuildkitePayload build() {
        return new GitLabProjectIntegrationsBuildkitePayload(projectUrl, token, enableSslVerification, pushEvents, mergeRequestsEvents, tagPushEvents, useInheritedSettings);
    }
}
