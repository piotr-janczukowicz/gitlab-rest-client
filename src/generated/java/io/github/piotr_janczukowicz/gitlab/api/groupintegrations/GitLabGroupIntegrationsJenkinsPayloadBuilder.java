package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIntegrationsJenkinsPayloadBuilder {

    private Boolean enableSslVerification;
    private String jenkinsUrl;
    private String projectName;
    private String username;
    private String password;
    private Boolean pushEvents;
    private Boolean mergeRequestsEvents;
    private Boolean tagPushEvents;
    private Boolean useInheritedSettings;

    private GitLabGroupIntegrationsJenkinsPayloadBuilder() {}

    public static GitLabGroupIntegrationsJenkinsPayloadBuilder builder() {
        return new GitLabGroupIntegrationsJenkinsPayloadBuilder();
    }

    public static GitLabGroupIntegrationsJenkinsPayloadBuilder builder(final GitLabGroupIntegrationsJenkinsPayload from) {
        return new GitLabGroupIntegrationsJenkinsPayloadBuilder()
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

    public GitLabGroupIntegrationsJenkinsPayloadBuilder enableSslVerification(final Boolean enableSslVerification) {
        this.enableSslVerification = enableSslVerification;
        return this;
    }

    public GitLabGroupIntegrationsJenkinsPayloadBuilder jenkinsUrl(final String jenkinsUrl) {
        this.jenkinsUrl = jenkinsUrl;
        return this;
    }

    public GitLabGroupIntegrationsJenkinsPayloadBuilder projectName(final String projectName) {
        this.projectName = projectName;
        return this;
    }

    public GitLabGroupIntegrationsJenkinsPayloadBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabGroupIntegrationsJenkinsPayloadBuilder password(final String password) {
        this.password = password;
        return this;
    }

    public GitLabGroupIntegrationsJenkinsPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabGroupIntegrationsJenkinsPayloadBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabGroupIntegrationsJenkinsPayloadBuilder tagPushEvents(final Boolean tagPushEvents) {
        this.tagPushEvents = tagPushEvents;
        return this;
    }

    public GitLabGroupIntegrationsJenkinsPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsJenkinsPayload build() {
        return new GitLabGroupIntegrationsJenkinsPayload(enableSslVerification, jenkinsUrl, projectName, username, password, pushEvents, mergeRequestsEvents, tagPushEvents, useInheritedSettings);
    }
}
