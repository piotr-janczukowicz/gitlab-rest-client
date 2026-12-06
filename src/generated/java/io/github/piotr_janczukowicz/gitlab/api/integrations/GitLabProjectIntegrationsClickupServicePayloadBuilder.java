package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsClickupServicePayloadBuilder {

    private String projectUrl;
    private String issuesUrl;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsClickupServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsClickupServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsClickupServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsClickupServicePayloadBuilder builder(final GitLabProjectIntegrationsClickupServicePayload from) {
        return new GitLabProjectIntegrationsClickupServicePayloadBuilder()
                .projectUrl(from.projectUrl())
                .issuesUrl(from.issuesUrl())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsClickupServicePayloadBuilder projectUrl(final String projectUrl) {
        this.projectUrl = projectUrl;
        return this;
    }

    public GitLabProjectIntegrationsClickupServicePayloadBuilder issuesUrl(final String issuesUrl) {
        this.issuesUrl = issuesUrl;
        return this;
    }

    public GitLabProjectIntegrationsClickupServicePayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsClickupServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsClickupServicePayload build() {
        return new GitLabProjectIntegrationsClickupServicePayload(projectUrl, issuesUrl, pushEvents, useInheritedSettings);
    }
}
