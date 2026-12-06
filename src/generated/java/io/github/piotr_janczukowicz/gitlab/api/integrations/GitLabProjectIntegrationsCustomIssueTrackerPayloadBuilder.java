package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsCustomIssueTrackerPayloadBuilder {

    private String projectUrl;
    private String issuesUrl;
    private String newIssueUrl;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsCustomIssueTrackerPayloadBuilder() {}

    public static GitLabProjectIntegrationsCustomIssueTrackerPayloadBuilder builder() {
        return new GitLabProjectIntegrationsCustomIssueTrackerPayloadBuilder();
    }

    public static GitLabProjectIntegrationsCustomIssueTrackerPayloadBuilder builder(final GitLabProjectIntegrationsCustomIssueTrackerPayload from) {
        return new GitLabProjectIntegrationsCustomIssueTrackerPayloadBuilder()
                .projectUrl(from.projectUrl())
                .issuesUrl(from.issuesUrl())
                .newIssueUrl(from.newIssueUrl())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsCustomIssueTrackerPayloadBuilder projectUrl(final String projectUrl) {
        this.projectUrl = projectUrl;
        return this;
    }

    public GitLabProjectIntegrationsCustomIssueTrackerPayloadBuilder issuesUrl(final String issuesUrl) {
        this.issuesUrl = issuesUrl;
        return this;
    }

    public GitLabProjectIntegrationsCustomIssueTrackerPayloadBuilder newIssueUrl(final String newIssueUrl) {
        this.newIssueUrl = newIssueUrl;
        return this;
    }

    public GitLabProjectIntegrationsCustomIssueTrackerPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsCustomIssueTrackerPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsCustomIssueTrackerPayload build() {
        return new GitLabProjectIntegrationsCustomIssueTrackerPayload(projectUrl, issuesUrl, newIssueUrl, pushEvents, useInheritedSettings);
    }
}
