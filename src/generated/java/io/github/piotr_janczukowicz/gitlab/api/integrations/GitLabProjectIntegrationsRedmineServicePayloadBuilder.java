package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsRedmineServicePayloadBuilder {

    private String projectUrl;
    private String issuesUrl;
    private String newIssueUrl;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsRedmineServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsRedmineServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsRedmineServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsRedmineServicePayloadBuilder builder(final GitLabProjectIntegrationsRedmineServicePayload from) {
        return new GitLabProjectIntegrationsRedmineServicePayloadBuilder()
                .projectUrl(from.projectUrl())
                .issuesUrl(from.issuesUrl())
                .newIssueUrl(from.newIssueUrl())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsRedmineServicePayloadBuilder projectUrl(final String projectUrl) {
        this.projectUrl = projectUrl;
        return this;
    }

    public GitLabProjectIntegrationsRedmineServicePayloadBuilder issuesUrl(final String issuesUrl) {
        this.issuesUrl = issuesUrl;
        return this;
    }

    public GitLabProjectIntegrationsRedmineServicePayloadBuilder newIssueUrl(final String newIssueUrl) {
        this.newIssueUrl = newIssueUrl;
        return this;
    }

    public GitLabProjectIntegrationsRedmineServicePayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsRedmineServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsRedmineServicePayload build() {
        return new GitLabProjectIntegrationsRedmineServicePayload(projectUrl, issuesUrl, newIssueUrl, pushEvents, useInheritedSettings);
    }
}
