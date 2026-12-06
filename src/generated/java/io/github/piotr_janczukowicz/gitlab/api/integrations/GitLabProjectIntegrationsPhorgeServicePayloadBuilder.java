package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsPhorgeServicePayloadBuilder {

    private String projectUrl;
    private String issuesUrl;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsPhorgeServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsPhorgeServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsPhorgeServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsPhorgeServicePayloadBuilder builder(final GitLabProjectIntegrationsPhorgeServicePayload from) {
        return new GitLabProjectIntegrationsPhorgeServicePayloadBuilder()
                .projectUrl(from.projectUrl())
                .issuesUrl(from.issuesUrl())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsPhorgeServicePayloadBuilder projectUrl(final String projectUrl) {
        this.projectUrl = projectUrl;
        return this;
    }

    public GitLabProjectIntegrationsPhorgeServicePayloadBuilder issuesUrl(final String issuesUrl) {
        this.issuesUrl = issuesUrl;
        return this;
    }

    public GitLabProjectIntegrationsPhorgeServicePayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsPhorgeServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsPhorgeServicePayload build() {
        return new GitLabProjectIntegrationsPhorgeServicePayload(projectUrl, issuesUrl, pushEvents, useInheritedSettings);
    }
}
