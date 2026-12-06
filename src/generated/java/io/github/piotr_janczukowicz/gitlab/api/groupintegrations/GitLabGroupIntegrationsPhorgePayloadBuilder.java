package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIntegrationsPhorgePayloadBuilder {

    private String projectUrl;
    private String issuesUrl;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabGroupIntegrationsPhorgePayloadBuilder() {}

    public static GitLabGroupIntegrationsPhorgePayloadBuilder builder() {
        return new GitLabGroupIntegrationsPhorgePayloadBuilder();
    }

    public static GitLabGroupIntegrationsPhorgePayloadBuilder builder(final GitLabGroupIntegrationsPhorgePayload from) {
        return new GitLabGroupIntegrationsPhorgePayloadBuilder()
                .projectUrl(from.projectUrl())
                .issuesUrl(from.issuesUrl())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabGroupIntegrationsPhorgePayloadBuilder projectUrl(final String projectUrl) {
        this.projectUrl = projectUrl;
        return this;
    }

    public GitLabGroupIntegrationsPhorgePayloadBuilder issuesUrl(final String issuesUrl) {
        this.issuesUrl = issuesUrl;
        return this;
    }

    public GitLabGroupIntegrationsPhorgePayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabGroupIntegrationsPhorgePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsPhorgePayload build() {
        return new GitLabGroupIntegrationsPhorgePayload(projectUrl, issuesUrl, pushEvents, useInheritedSettings);
    }
}
