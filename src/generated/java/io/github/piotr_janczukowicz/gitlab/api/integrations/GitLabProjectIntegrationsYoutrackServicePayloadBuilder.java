package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsYoutrackServicePayloadBuilder {

    private String projectUrl;
    private String issuesUrl;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsYoutrackServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsYoutrackServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsYoutrackServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsYoutrackServicePayloadBuilder builder(final GitLabProjectIntegrationsYoutrackServicePayload from) {
        return new GitLabProjectIntegrationsYoutrackServicePayloadBuilder()
                .projectUrl(from.projectUrl())
                .issuesUrl(from.issuesUrl())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsYoutrackServicePayloadBuilder projectUrl(final String projectUrl) {
        this.projectUrl = projectUrl;
        return this;
    }

    public GitLabProjectIntegrationsYoutrackServicePayloadBuilder issuesUrl(final String issuesUrl) {
        this.issuesUrl = issuesUrl;
        return this;
    }

    public GitLabProjectIntegrationsYoutrackServicePayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsYoutrackServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsYoutrackServicePayload build() {
        return new GitLabProjectIntegrationsYoutrackServicePayload(projectUrl, issuesUrl, pushEvents, useInheritedSettings);
    }
}
