package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsCustomIssueTrackerServicePayloadBuilder {

    private String projectUrl;
    private String issuesUrl;
    private String newIssueUrl;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsCustomIssueTrackerServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsCustomIssueTrackerServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsCustomIssueTrackerServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsCustomIssueTrackerServicePayloadBuilder builder(final GitLabProjectIntegrationsCustomIssueTrackerServicePayload from) {
        return new GitLabProjectIntegrationsCustomIssueTrackerServicePayloadBuilder()
                .projectUrl(from.projectUrl())
                .issuesUrl(from.issuesUrl())
                .newIssueUrl(from.newIssueUrl())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsCustomIssueTrackerServicePayloadBuilder projectUrl(final String projectUrl) {
        this.projectUrl = projectUrl;
        return this;
    }

    public GitLabProjectIntegrationsCustomIssueTrackerServicePayloadBuilder issuesUrl(final String issuesUrl) {
        this.issuesUrl = issuesUrl;
        return this;
    }

    public GitLabProjectIntegrationsCustomIssueTrackerServicePayloadBuilder newIssueUrl(final String newIssueUrl) {
        this.newIssueUrl = newIssueUrl;
        return this;
    }

    public GitLabProjectIntegrationsCustomIssueTrackerServicePayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsCustomIssueTrackerServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsCustomIssueTrackerServicePayload build() {
        return new GitLabProjectIntegrationsCustomIssueTrackerServicePayload(projectUrl, issuesUrl, newIssueUrl, pushEvents, useInheritedSettings);
    }
}
