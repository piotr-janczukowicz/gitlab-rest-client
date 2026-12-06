package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsEwmPayloadBuilder {

    private String projectUrl;
    private String issuesUrl;
    private String newIssueUrl;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsEwmPayloadBuilder() {}

    public static GitLabProjectIntegrationsEwmPayloadBuilder builder() {
        return new GitLabProjectIntegrationsEwmPayloadBuilder();
    }

    public static GitLabProjectIntegrationsEwmPayloadBuilder builder(final GitLabProjectIntegrationsEwmPayload from) {
        return new GitLabProjectIntegrationsEwmPayloadBuilder()
                .projectUrl(from.projectUrl())
                .issuesUrl(from.issuesUrl())
                .newIssueUrl(from.newIssueUrl())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsEwmPayloadBuilder projectUrl(final String projectUrl) {
        this.projectUrl = projectUrl;
        return this;
    }

    public GitLabProjectIntegrationsEwmPayloadBuilder issuesUrl(final String issuesUrl) {
        this.issuesUrl = issuesUrl;
        return this;
    }

    public GitLabProjectIntegrationsEwmPayloadBuilder newIssueUrl(final String newIssueUrl) {
        this.newIssueUrl = newIssueUrl;
        return this;
    }

    public GitLabProjectIntegrationsEwmPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsEwmPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsEwmPayload build() {
        return new GitLabProjectIntegrationsEwmPayload(projectUrl, issuesUrl, newIssueUrl, pushEvents, useInheritedSettings);
    }
}
