package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIntegrationsTeamcityPayloadBuilder {

    private Boolean enableSslVerification;
    private String teamcityUrl;
    private String buildType;
    private String username;
    private String password;
    private Boolean pushEvents;
    private Boolean mergeRequestsEvents;
    private Boolean useInheritedSettings;

    private GitLabGroupIntegrationsTeamcityPayloadBuilder() {}

    public static GitLabGroupIntegrationsTeamcityPayloadBuilder builder() {
        return new GitLabGroupIntegrationsTeamcityPayloadBuilder();
    }

    public static GitLabGroupIntegrationsTeamcityPayloadBuilder builder(final GitLabGroupIntegrationsTeamcityPayload from) {
        return new GitLabGroupIntegrationsTeamcityPayloadBuilder()
                .enableSslVerification(from.enableSslVerification())
                .teamcityUrl(from.teamcityUrl())
                .buildType(from.buildType())
                .username(from.username())
                .password(from.password())
                .pushEvents(from.pushEvents())
                .mergeRequestsEvents(from.mergeRequestsEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabGroupIntegrationsTeamcityPayloadBuilder enableSslVerification(final Boolean enableSslVerification) {
        this.enableSslVerification = enableSslVerification;
        return this;
    }

    public GitLabGroupIntegrationsTeamcityPayloadBuilder teamcityUrl(final String teamcityUrl) {
        this.teamcityUrl = teamcityUrl;
        return this;
    }

    public GitLabGroupIntegrationsTeamcityPayloadBuilder buildType(final String buildType) {
        this.buildType = buildType;
        return this;
    }

    public GitLabGroupIntegrationsTeamcityPayloadBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabGroupIntegrationsTeamcityPayloadBuilder password(final String password) {
        this.password = password;
        return this;
    }

    public GitLabGroupIntegrationsTeamcityPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabGroupIntegrationsTeamcityPayloadBuilder mergeRequestsEvents(final Boolean mergeRequestsEvents) {
        this.mergeRequestsEvents = mergeRequestsEvents;
        return this;
    }

    public GitLabGroupIntegrationsTeamcityPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsTeamcityPayload build() {
        return new GitLabGroupIntegrationsTeamcityPayload(enableSslVerification, teamcityUrl, buildType, username, password, pushEvents, mergeRequestsEvents, useInheritedSettings);
    }
}
