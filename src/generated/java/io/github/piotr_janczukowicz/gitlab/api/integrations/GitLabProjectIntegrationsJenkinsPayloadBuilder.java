package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsJenkinsPayloadBuilder {

    private Boolean enableSslVerification;
    private String jenkinsUrl;
    private String projectName;
    private String username;
    private String password;
    private Boolean pushEvents;
    private Boolean mergeRequestsEvents;
    private Boolean tagPushEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsJenkinsPayloadBuilder() {}

    public static GitLabProjectIntegrationsJenkinsPayloadBuilder builder() {
        return new GitLabProjectIntegrationsJenkinsPayloadBuilder();
    }

    public static GitLabProjectIntegrationsJenkinsPayloadBuilder builder(final GitLabProjectIntegrationsJenkinsPayload from) {
        return new GitLabProjectIntegrationsJenkinsPayloadBuilder()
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

    public GitLabProjectIntegrationsJenkinsPayloadBuilder enableSslVerification(final Boolean enableSslVerification) {
        this.enableSslVerification = enableSslVerification;
        return this;
    }

    public GitLabProjectIntegrationsJenkinsPayloadBuilder jenkinsUrl(final String jenkinsUrl) {
        this.jenkinsUrl = jenkinsUrl;
        return this;
    }

    public GitLabProjectIntegrationsJenkinsPayloadBuilder projectName(final String projectName) {
        this.projectName = projectName;
        return this;
    }

    public GitLabProjectIntegrationsJenkinsPayloadBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabProjectIntegrationsJenkinsPayloadBuilder password(final String password) {
        this.password = password;
        return this;
    }

    public GitLabProjectIntegrationsJenkinsPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsJenkinsPayloadBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabProjectIntegrationsJenkinsPayloadBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabProjectIntegrationsJenkinsPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsJenkinsPayload build() {
        return new GitLabProjectIntegrationsJenkinsPayload(enableSslVerification, jenkinsUrl, projectName, username, password, pushEvents, mergeRequestsEvents, tagPushEvents, useInheritedSettings);
    }
}
