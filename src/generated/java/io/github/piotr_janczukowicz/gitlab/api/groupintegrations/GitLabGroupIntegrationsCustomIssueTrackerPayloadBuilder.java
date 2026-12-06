package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIntegrationsCustomIssueTrackerPayloadBuilder {

    private String projectUrl;
    private String issuesUrl;
    private String newIssueUrl;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabGroupIntegrationsCustomIssueTrackerPayloadBuilder() {}

    public static GitLabGroupIntegrationsCustomIssueTrackerPayloadBuilder builder() {
        return new GitLabGroupIntegrationsCustomIssueTrackerPayloadBuilder();
    }

    public static GitLabGroupIntegrationsCustomIssueTrackerPayloadBuilder builder(final GitLabGroupIntegrationsCustomIssueTrackerPayload from) {
        return new GitLabGroupIntegrationsCustomIssueTrackerPayloadBuilder()
                .projectUrl(from.projectUrl())
                .issuesUrl(from.issuesUrl())
                .newIssueUrl(from.newIssueUrl())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabGroupIntegrationsCustomIssueTrackerPayloadBuilder projectUrl(final String projectUrl) {
        this.projectUrl = projectUrl;
        return this;
    }

    public GitLabGroupIntegrationsCustomIssueTrackerPayloadBuilder issuesUrl(final String issuesUrl) {
        this.issuesUrl = issuesUrl;
        return this;
    }

    public GitLabGroupIntegrationsCustomIssueTrackerPayloadBuilder newIssueUrl(final String newIssueUrl) {
        this.newIssueUrl = newIssueUrl;
        return this;
    }

    public GitLabGroupIntegrationsCustomIssueTrackerPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabGroupIntegrationsCustomIssueTrackerPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsCustomIssueTrackerPayload build() {
        return new GitLabGroupIntegrationsCustomIssueTrackerPayload(projectUrl, issuesUrl, newIssueUrl, pushEvents, useInheritedSettings);
    }
}
