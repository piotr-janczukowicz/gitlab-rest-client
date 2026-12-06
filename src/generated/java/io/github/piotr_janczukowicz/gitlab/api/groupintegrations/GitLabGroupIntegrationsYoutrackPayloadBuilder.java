package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIntegrationsYoutrackPayloadBuilder {

    private String projectUrl;
    private String issuesUrl;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabGroupIntegrationsYoutrackPayloadBuilder() {}

    public static GitLabGroupIntegrationsYoutrackPayloadBuilder builder() {
        return new GitLabGroupIntegrationsYoutrackPayloadBuilder();
    }

    public static GitLabGroupIntegrationsYoutrackPayloadBuilder builder(final GitLabGroupIntegrationsYoutrackPayload from) {
        return new GitLabGroupIntegrationsYoutrackPayloadBuilder()
                .projectUrl(from.projectUrl())
                .issuesUrl(from.issuesUrl())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabGroupIntegrationsYoutrackPayloadBuilder projectUrl(final String projectUrl) {
        this.projectUrl = projectUrl;
        return this;
    }

    public GitLabGroupIntegrationsYoutrackPayloadBuilder issuesUrl(final String issuesUrl) {
        this.issuesUrl = issuesUrl;
        return this;
    }

    public GitLabGroupIntegrationsYoutrackPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabGroupIntegrationsYoutrackPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsYoutrackPayload build() {
        return new GitLabGroupIntegrationsYoutrackPayload(projectUrl, issuesUrl, pushEvents, useInheritedSettings);
    }
}
