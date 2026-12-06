package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsTeamcityServicePayloadBuilder {

    private Boolean enableSslVerification;
    private String teamcityUrl;
    private String buildType;
    private String username;
    private String password;
    private Boolean pushEvents;
    private Boolean mergeRequestsEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsTeamcityServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsTeamcityServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsTeamcityServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsTeamcityServicePayloadBuilder builder(final GitLabProjectIntegrationsTeamcityServicePayload from) {
        return new GitLabProjectIntegrationsTeamcityServicePayloadBuilder()
                .enableSslVerification(from.enableSslVerification())
                .teamcityUrl(from.teamcityUrl())
                .buildType(from.buildType())
                .username(from.username())
                .password(from.password())
                .pushEvents(from.pushEvents())
                .mergeRequestsEvents(from.mergeRequestsEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsTeamcityServicePayloadBuilder enableSslVerification(final Boolean enableSslVerification) {
        this.enableSslVerification = enableSslVerification;
        return this;
    }

    public GitLabProjectIntegrationsTeamcityServicePayloadBuilder teamcityUrl(final String teamcityUrl) {
        this.teamcityUrl = teamcityUrl;
        return this;
    }

    public GitLabProjectIntegrationsTeamcityServicePayloadBuilder buildType(final String buildType) {
        this.buildType = buildType;
        return this;
    }

    public GitLabProjectIntegrationsTeamcityServicePayloadBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabProjectIntegrationsTeamcityServicePayloadBuilder password(final String password) {
        this.password = password;
        return this;
    }

    public GitLabProjectIntegrationsTeamcityServicePayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsTeamcityServicePayloadBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabProjectIntegrationsTeamcityServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsTeamcityServicePayload build() {
        return new GitLabProjectIntegrationsTeamcityServicePayload(enableSslVerification, teamcityUrl, buildType, username, password, pushEvents, mergeRequestsEvents, useInheritedSettings);
    }
}
