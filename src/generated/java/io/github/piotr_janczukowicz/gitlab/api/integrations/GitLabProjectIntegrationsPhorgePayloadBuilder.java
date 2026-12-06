package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsPhorgePayloadBuilder {

    private String projectUrl;
    private String issuesUrl;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsPhorgePayloadBuilder() {}

    public static GitLabProjectIntegrationsPhorgePayloadBuilder builder() {
        return new GitLabProjectIntegrationsPhorgePayloadBuilder();
    }

    public static GitLabProjectIntegrationsPhorgePayloadBuilder builder(final GitLabProjectIntegrationsPhorgePayload from) {
        return new GitLabProjectIntegrationsPhorgePayloadBuilder()
                .projectUrl(from.projectUrl())
                .issuesUrl(from.issuesUrl())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsPhorgePayloadBuilder projectUrl(final String projectUrl) {
        this.projectUrl = projectUrl;
        return this;
    }

    public GitLabProjectIntegrationsPhorgePayloadBuilder issuesUrl(final String issuesUrl) {
        this.issuesUrl = issuesUrl;
        return this;
    }

    public GitLabProjectIntegrationsPhorgePayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsPhorgePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsPhorgePayload build() {
        return new GitLabProjectIntegrationsPhorgePayload(projectUrl, issuesUrl, pushEvents, useInheritedSettings);
    }
}
