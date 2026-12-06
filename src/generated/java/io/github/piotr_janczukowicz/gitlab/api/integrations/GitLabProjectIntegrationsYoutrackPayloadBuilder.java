package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsYoutrackPayloadBuilder {

    private String projectUrl;
    private String issuesUrl;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsYoutrackPayloadBuilder() {}

    public static GitLabProjectIntegrationsYoutrackPayloadBuilder builder() {
        return new GitLabProjectIntegrationsYoutrackPayloadBuilder();
    }

    public static GitLabProjectIntegrationsYoutrackPayloadBuilder builder(final GitLabProjectIntegrationsYoutrackPayload from) {
        return new GitLabProjectIntegrationsYoutrackPayloadBuilder()
                .projectUrl(from.projectUrl())
                .issuesUrl(from.issuesUrl())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsYoutrackPayloadBuilder projectUrl(final String projectUrl) {
        this.projectUrl = projectUrl;
        return this;
    }

    public GitLabProjectIntegrationsYoutrackPayloadBuilder issuesUrl(final String issuesUrl) {
        this.issuesUrl = issuesUrl;
        return this;
    }

    public GitLabProjectIntegrationsYoutrackPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsYoutrackPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsYoutrackPayload build() {
        return new GitLabProjectIntegrationsYoutrackPayload(projectUrl, issuesUrl, pushEvents, useInheritedSettings);
    }
}
