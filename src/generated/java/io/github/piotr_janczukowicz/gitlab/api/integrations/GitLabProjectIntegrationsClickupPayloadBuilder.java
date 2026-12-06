package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsClickupPayloadBuilder {

    private String projectUrl;
    private String issuesUrl;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsClickupPayloadBuilder() {}

    public static GitLabProjectIntegrationsClickupPayloadBuilder builder() {
        return new GitLabProjectIntegrationsClickupPayloadBuilder();
    }

    public static GitLabProjectIntegrationsClickupPayloadBuilder builder(final GitLabProjectIntegrationsClickupPayload from) {
        return new GitLabProjectIntegrationsClickupPayloadBuilder()
                .projectUrl(from.projectUrl())
                .issuesUrl(from.issuesUrl())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsClickupPayloadBuilder projectUrl(final String projectUrl) {
        this.projectUrl = projectUrl;
        return this;
    }

    public GitLabProjectIntegrationsClickupPayloadBuilder issuesUrl(final String issuesUrl) {
        this.issuesUrl = issuesUrl;
        return this;
    }

    public GitLabProjectIntegrationsClickupPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsClickupPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsClickupPayload build() {
        return new GitLabProjectIntegrationsClickupPayload(projectUrl, issuesUrl, pushEvents, useInheritedSettings);
    }
}
