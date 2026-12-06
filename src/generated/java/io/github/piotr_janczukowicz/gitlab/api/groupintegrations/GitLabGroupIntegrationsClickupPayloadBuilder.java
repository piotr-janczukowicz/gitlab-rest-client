package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIntegrationsClickupPayloadBuilder {

    private String projectUrl;
    private String issuesUrl;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabGroupIntegrationsClickupPayloadBuilder() {}

    public static GitLabGroupIntegrationsClickupPayloadBuilder builder() {
        return new GitLabGroupIntegrationsClickupPayloadBuilder();
    }

    public static GitLabGroupIntegrationsClickupPayloadBuilder builder(final GitLabGroupIntegrationsClickupPayload from) {
        return new GitLabGroupIntegrationsClickupPayloadBuilder()
                .projectUrl(from.projectUrl())
                .issuesUrl(from.issuesUrl())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabGroupIntegrationsClickupPayloadBuilder projectUrl(final String projectUrl) {
        this.projectUrl = projectUrl;
        return this;
    }

    public GitLabGroupIntegrationsClickupPayloadBuilder issuesUrl(final String issuesUrl) {
        this.issuesUrl = issuesUrl;
        return this;
    }

    public GitLabGroupIntegrationsClickupPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabGroupIntegrationsClickupPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsClickupPayload build() {
        return new GitLabGroupIntegrationsClickupPayload(projectUrl, issuesUrl, pushEvents, useInheritedSettings);
    }
}
