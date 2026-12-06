package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsBugzillaPayloadBuilder {

    private String projectUrl;
    private String issuesUrl;
    private String newIssueUrl;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsBugzillaPayloadBuilder() {}

    public static GitLabProjectIntegrationsBugzillaPayloadBuilder builder() {
        return new GitLabProjectIntegrationsBugzillaPayloadBuilder();
    }

    public static GitLabProjectIntegrationsBugzillaPayloadBuilder builder(final GitLabProjectIntegrationsBugzillaPayload from) {
        return new GitLabProjectIntegrationsBugzillaPayloadBuilder()
                .projectUrl(from.projectUrl())
                .issuesUrl(from.issuesUrl())
                .newIssueUrl(from.newIssueUrl())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsBugzillaPayloadBuilder projectUrl(final String projectUrl) {
        this.projectUrl = projectUrl;
        return this;
    }

    public GitLabProjectIntegrationsBugzillaPayloadBuilder issuesUrl(final String issuesUrl) {
        this.issuesUrl = issuesUrl;
        return this;
    }

    public GitLabProjectIntegrationsBugzillaPayloadBuilder newIssueUrl(final String newIssueUrl) {
        this.newIssueUrl = newIssueUrl;
        return this;
    }

    public GitLabProjectIntegrationsBugzillaPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsBugzillaPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsBugzillaPayload build() {
        return new GitLabProjectIntegrationsBugzillaPayload(projectUrl, issuesUrl, newIssueUrl, pushEvents, useInheritedSettings);
    }
}
