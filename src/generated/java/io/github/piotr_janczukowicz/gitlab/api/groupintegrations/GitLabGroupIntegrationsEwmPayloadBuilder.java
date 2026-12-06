package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIntegrationsEwmPayloadBuilder {

    private String projectUrl;
    private String issuesUrl;
    private String newIssueUrl;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabGroupIntegrationsEwmPayloadBuilder() {}

    public static GitLabGroupIntegrationsEwmPayloadBuilder builder() {
        return new GitLabGroupIntegrationsEwmPayloadBuilder();
    }

    public static GitLabGroupIntegrationsEwmPayloadBuilder builder(final GitLabGroupIntegrationsEwmPayload from) {
        return new GitLabGroupIntegrationsEwmPayloadBuilder()
                .projectUrl(from.projectUrl())
                .issuesUrl(from.issuesUrl())
                .newIssueUrl(from.newIssueUrl())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabGroupIntegrationsEwmPayloadBuilder projectUrl(final String projectUrl) {
        this.projectUrl = projectUrl;
        return this;
    }

    public GitLabGroupIntegrationsEwmPayloadBuilder issuesUrl(final String issuesUrl) {
        this.issuesUrl = issuesUrl;
        return this;
    }

    public GitLabGroupIntegrationsEwmPayloadBuilder newIssueUrl(final String newIssueUrl) {
        this.newIssueUrl = newIssueUrl;
        return this;
    }

    public GitLabGroupIntegrationsEwmPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabGroupIntegrationsEwmPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsEwmPayload build() {
        return new GitLabGroupIntegrationsEwmPayload(projectUrl, issuesUrl, newIssueUrl, pushEvents, useInheritedSettings);
    }
}
