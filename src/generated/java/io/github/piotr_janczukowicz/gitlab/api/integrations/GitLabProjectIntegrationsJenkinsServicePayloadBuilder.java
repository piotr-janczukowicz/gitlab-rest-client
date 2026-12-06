package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsJenkinsServicePayloadBuilder {

    private Boolean enableSslVerification;
    private String jenkinsUrl;
    private String projectName;
    private String username;
    private String password;
    private Boolean pushEvents;
    private Boolean mergeRequestsEvents;
    private Boolean tagPushEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsJenkinsServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsJenkinsServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsJenkinsServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsJenkinsServicePayloadBuilder builder(final GitLabProjectIntegrationsJenkinsServicePayload from) {
        return new GitLabProjectIntegrationsJenkinsServicePayloadBuilder()
                .enableSslVerification(from.enableSslVerification())
                .jenkinsUrl(from.jenkinsUrl())
                .projectName(from.projectName())
                .username(from.username())
                .password(from.password())
                .pushEvents(from.pushEvents())
                .mergeRequestsEvents(from.mergeRequestsEvents())
                .tagPushEvents(from.tagPushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsJenkinsServicePayloadBuilder enableSslVerification(final Boolean enableSslVerification) {
        this.enableSslVerification = enableSslVerification;
        return this;
    }

    public GitLabProjectIntegrationsJenkinsServicePayloadBuilder jenkinsUrl(final String jenkinsUrl) {
        this.jenkinsUrl = jenkinsUrl;
        return this;
    }

    public GitLabProjectIntegrationsJenkinsServicePayloadBuilder projectName(final String projectName) {
        this.projectName = projectName;
        return this;
    }

    public GitLabProjectIntegrationsJenkinsServicePayloadBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabProjectIntegrationsJenkinsServicePayloadBuilder password(final String password) {
        this.password = password;
        return this;
    }

    public GitLabProjectIntegrationsJenkinsServicePayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsJenkinsServicePayloadBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabProjectIntegrationsJenkinsServicePayloadBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabProjectIntegrationsJenkinsServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsJenkinsServicePayload build() {
        return new GitLabProjectIntegrationsJenkinsServicePayload(enableSslVerification, jenkinsUrl, projectName, username, password, pushEvents, mergeRequestsEvents, tagPushEvents, useInheritedSettings);
    }
}
