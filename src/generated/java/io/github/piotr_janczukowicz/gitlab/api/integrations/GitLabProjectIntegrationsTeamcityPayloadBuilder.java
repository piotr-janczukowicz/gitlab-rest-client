package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsTeamcityPayloadBuilder {

    private Boolean enableSslVerification;
    private String teamcityUrl;
    private String buildType;
    private String username;
    private String password;
    private Boolean pushEvents;
    private Boolean mergeRequestsEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsTeamcityPayloadBuilder() {}

    public static GitLabProjectIntegrationsTeamcityPayloadBuilder builder() {
        return new GitLabProjectIntegrationsTeamcityPayloadBuilder();
    }

    public static GitLabProjectIntegrationsTeamcityPayloadBuilder builder(final GitLabProjectIntegrationsTeamcityPayload from) {
        return new GitLabProjectIntegrationsTeamcityPayloadBuilder()
                .enableSslVerification(from.enableSslVerification())
                .teamcityUrl(from.teamcityUrl())
                .buildType(from.buildType())
                .username(from.username())
                .password(from.password())
                .pushEvents(from.pushEvents())
                .mergeRequestsEvents(from.mergeRequestsEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsTeamcityPayloadBuilder enableSslVerification(final Boolean enableSslVerification) {
        this.enableSslVerification = enableSslVerification;
        return this;
    }

    public GitLabProjectIntegrationsTeamcityPayloadBuilder teamcityUrl(final String teamcityUrl) {
        this.teamcityUrl = teamcityUrl;
        return this;
    }

    public GitLabProjectIntegrationsTeamcityPayloadBuilder buildType(final String buildType) {
        this.buildType = buildType;
        return this;
    }

    public GitLabProjectIntegrationsTeamcityPayloadBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabProjectIntegrationsTeamcityPayloadBuilder password(final String password) {
        this.password = password;
        return this;
    }

    public GitLabProjectIntegrationsTeamcityPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsTeamcityPayloadBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabProjectIntegrationsTeamcityPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsTeamcityPayload build() {
        return new GitLabProjectIntegrationsTeamcityPayload(enableSslVerification, teamcityUrl, buildType, username, password, pushEvents, mergeRequestsEvents, useInheritedSettings);
    }
}
